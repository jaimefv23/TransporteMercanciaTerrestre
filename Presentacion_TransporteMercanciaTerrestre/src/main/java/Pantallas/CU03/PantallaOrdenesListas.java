/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pantallas.CU03;

import Control.ControlMercanciaTerrestre;
import DTOS.OrdenTransporteDTO;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

/**
 *
 * @author alex
 */
public class PantallaOrdenesListas extends JFrame {

    private static final Color FONDO = new Color(56, 56, 56);
    private static final Color PANEL = new Color(44, 44, 44);
    private static final Color FILA = new Color(64, 64, 64);
    private static final Color NARANJA = new Color(255, 140, 30);
    private static final String[] MESES = {"Ene", "Feb", "Mar", "Abr", "May", "Jun",
        "Jul", "Ago", "Sep", "Oct", "Nov", "Dic"};

    private ControlMercanciaTerrestre control;
    private List<OrdenTransporteDTO> ordenes;

    private JButton btnRegresar;

    // centro de cada columna (Folio, Fecha Registro, Origen / Destino, Estado, Mercancía) y su ancho
    private static final int[] CENTRO = {80, 205, 360, 505, 640};
    private static final int[] ANCHO = {110, 120, 200, 100, 150};

    public PantallaOrdenesListas(ControlMercanciaTerrestre control, List<OrdenTransporteDTO> ordenes) {
        this.control = control;
        this.ordenes = ordenes != null ? ordenes : new ArrayList<>();
        initComponents();
        this.setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Ordenes Listas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 660);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(null);
        panelPrincipal.setBackground(FONDO);
        panelPrincipal.add(encabezado(control.getNombreUsuario(), 845));

        // badge
        JPanel badge = panelRedondo(NARANJA, null, 20);
        badge.setLayout(new GridBagLayout());
        badge.setBounds(75, 88, 300, 38);
        JLabel lblBadge = new JLabel("Órdenes Listas para Salida");
        lblBadge.setFont(new Font("SansSerif", Font.BOLD, 17));
        lblBadge.setForeground(Color.WHITE);
        badge.add(lblBadge);
        panelPrincipal.add(badge);

        // tabla
        JPanel panelTabla = panelRedondo(PANEL, null, 22);
        panelTabla.setLayout(null);
        panelTabla.setBounds(75, 150, 750, 390);
        panelPrincipal.add(panelTabla);

        String[] columnas = {"Folio", "Fecha Registro", "Origen / Destino", "Estado", "Mercancía"};
        for (int i = 0; i < columnas.length; i++) {
            JLabel lbl = valor(columnas[i]);
            lbl.setHorizontalAlignment(SwingConstants.CENTER);
            lbl.setBounds(20 + CENTRO[i] - ANCHO[i] / 2, 14, ANCHO[i], 22);
            panelTabla.add(lbl);
        }
        panelTabla.add(linea(NARANJA, 0, 46, 750, 1));

        JPanel filas = new JPanel(null);
        filas.setOpaque(false);
        int y = 0;
        for (OrdenTransporteDTO o : ordenes) {
            filas.add(crearFila(o, y));
            y += 56;
        }
        filas.setPreferredSize(new Dimension(710, Math.max(y, 1)));
        JScrollPane scroll = new JScrollPane(filas);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);
        scroll.setBounds(20, 62, 715, 290);
        panelTabla.add(scroll);
        panelTabla.add(linea(NARANJA, 0, 370, 750, 1));

        btnRegresar = boton("Regresar");
        btnRegresar.setBounds(75, 555, 170, 34);
        btnRegresar.addActionListener(this::btnRegresarActionPerformed);
        panelPrincipal.add(btnRegresar);

        panelPrincipal.add(linea(NARANJA, 30, 605, 830, 1));
        setContentPane(panelPrincipal);
    }

    // una fila gris clicable con los datos de la orden
    private JPanel crearFila(OrdenTransporteDTO orden, int y) {
        JPanel fila = new JPanel(null);
        fila.setBackground(FILA);
        fila.setBounds(0, y, 710, 46);
        fila.setCursor(new Cursor(Cursor.HAND_CURSOR));
        String[] datos = {orden.getFolio(), fechaCorta(orden.getFechaEmision()),
            texto(orden.getOrigen()) + " a " + texto(orden.getDestino()), estado(orden.getEstado()), texto(orden.getMercancia())};
        for (int i = 0; i < datos.length; i++) {
            JLabel lbl = valor(datos[i]);
            lbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
            lbl.setHorizontalAlignment(SwingConstants.CENTER);
            lbl.setToolTipText(datos[i]);
            lbl.setBounds(CENTRO[i] - ANCHO[i] / 2, 12, ANCHO[i], 22);
            if (i == 3) {
                lbl.setForeground(NARANJA);
            }
            fila.add(lbl);
        }
        fila.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                fila.setBackground(new Color(85, 85, 85));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                fila.setBackground(FILA);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                control.seleccionarOrdenLista(orden.getFolio());
            }
        });
        return fila;
    }

    private void btnRegresarActionPerformed(ActionEvent evt) {
        control.irAMenuClientes();
    }

    // ---------- estilo (igual en las pantallas del CU-03)

    // líneas naranjas arriba y abajo, con el ícono y el nombre del usuario en sesión
    private JPanel encabezado(String nombreUsuario, int ancho) {
        JPanel panel = new JPanel(null);
        panel.setOpaque(false);
        panel.setBounds(20, 6, ancho, 62);
        panel.add(linea(NARANJA, 0, 4, ancho, 1));
        JLabel icono = new JLabel(new IconoUsuario());
        icono.setBounds(14, 15, 34, 34);
        panel.add(icono);
        JLabel nombre = new JLabel(nombreUsuario);
        nombre.setFont(new Font("SansSerif", Font.PLAIN, 13));
        nombre.setForeground(Color.WHITE);
        nombre.setBounds(58, 20, 400, 24);
        panel.add(nombre);
        panel.add(linea(NARANJA, 0, 57, ancho, 1));
        return panel;
    }

    private JPanel linea(Color color, int x, int y, int ancho, int alto) {
        JPanel linea = new JPanel();
        linea.setBackground(color);
        linea.setBounds(x, y, ancho, alto);
        return linea;
    }

    private JPanel panelRedondo(Color fondo, Color borde, int radio) {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(fondo);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, radio, radio));
                if (borde != null) {
                    g2.setColor(borde);
                    g2.draw(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, radio, radio));
                }
                g2.dispose();
            }
        };
        panel.setOpaque(false);
        return panel;
    }

    private JButton boton(String texto) {
        JButton btn = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(NARANJA);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), getHeight(), getHeight()));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("SansSerif", Font.BOLD, 15));
        btn.setForeground(Color.WHITE);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private JLabel valor(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lbl.setForeground(Color.WHITE);
        return lbl;
    }

    private String texto(String texto) {
        return texto == null || texto.isBlank() ? "-" : texto;
    }

    // "EN_CAMINO" -> "EN CAMINO"
    private String estado(String estado) {
        return estado == null ? "-" : estado.replace('_', ' ');
    }

    // 04/Nov/2026, como en el Figma
    private String fechaCorta(LocalDate fecha) {
        if (fecha == null) {
            return "-";
        }
        return String.format("%02d/%s/%d", fecha.getDayOfMonth(), MESES[fecha.getMonthValue() - 1], fecha.getYear());
    }

    private static class IconoUsuario implements Icon {

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.WHITE);
            g2.fill(new Ellipse2D.Float(x, y, 34, 34));
            g2.setColor(new Color(30, 30, 30));
            g2.fill(new Ellipse2D.Float(x + 11, y + 6, 12, 12));
            g2.setClip(new Ellipse2D.Float(x + 2, y + 2, 30, 30));
            g2.fill(new Ellipse2D.Float(x + 5, y + 20, 24, 20));
            g2.dispose();
        }

        @Override
        public int getIconWidth() {
            return 34;
        }

        @Override
        public int getIconHeight() {
            return 34;
        }
    }
}
