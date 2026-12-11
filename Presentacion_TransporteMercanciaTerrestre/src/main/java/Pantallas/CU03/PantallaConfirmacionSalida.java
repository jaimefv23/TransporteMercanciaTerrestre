/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pantallas.CU03;

import Control.ControlMercanciaTerrestre;
import DTOS.AsignacionOrdenDTO;
import DTOS.OrdenTransporteDTO;
import DTOS.RegistroSalidaDTO;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/**
 *
 * @author alex
 */
public class PantallaConfirmacionSalida extends JFrame {

    private static final Color FONDO = new Color(56, 56, 56);
    private static final Color PANEL = new Color(44, 44, 44);
    private static final Color NARANJA = new Color(255, 140, 30);
    private static final Color AMARILLO = new Color(240, 220, 0);
    private static final Color VERDE = new Color(20, 150, 40);
    private static final Color GRIS_LINEA = new Color(85, 85, 85);

    private ControlMercanciaTerrestre control;
    private RegistroSalidaDTO registro;
    private AsignacionOrdenDTO asignacion;

    private JButton btnRegresar;

    private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy - hh:mm a", Locale.US);

    public PantallaConfirmacionSalida(ControlMercanciaTerrestre control, RegistroSalidaDTO registro) {
        this.control = control;
        this.registro = registro;
        this.asignacion = registro.getAsignacion();
        initComponents();
        this.setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Confirmacion de Salida");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 740);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(null);
        panelPrincipal.setBackground(FONDO);
        panelPrincipal.add(encabezado(control.getNombreUsuario(), 765));

        OrdenTransporteDTO orden = asignacion.getOrden();
        JPanel barra = barraOrden(orden.getFolio(), orden.getCliente());
        barra.setBounds(30, 80, 745, 36);
        panelPrincipal.add(barra);

        JPanel aviso = aviso("¡Salida registrada correctamente!", null);
        aviso.setBounds(30, 128, 745, 44);
        panelPrincipal.add(aviso);

        // ---- tarjeta de resumen
        JPanel card = panelRedondo(PANEL, new Color(120, 70, 20), 20);
        card.setLayout(null);
        card.setBounds(30, 186, 745, 438);
        panelPrincipal.add(card);

        JLabel lblTitulo = titulo("RESUMEN DE LA ORDEN");
        lblTitulo.setBounds(20, 18, 350, 24);
        card.add(lblTitulo);
        card.add(linea(GRIS_LINEA, 20, 52, 705, 1));

        // la fecha y hora reales en que salió (la pone el gestor al registrar)
        String fechaSalida = registro.getFechaSalida() != null ? registro.getFechaSalida().format(formato) : "-";
        String tipoUnidad = orden.getTipoUnidad() != null ? orden.getTipoUnidad().getNombre() : "-";
        String unidad = asignacion.getUnidad() != null ? asignacion.getUnidad().getNombre() : "-";
        String operador = asignacion.getOperador() != null ? asignacion.getOperador().getNombre() : "-";

        // columna izquierda
        int yL = 66;
        agregarCampo(card, "Folio de Orden:", orden.getFolio(), 20, yL, null); yL += 44;
        agregarCampo(card, "Cliente:", texto(orden.getCliente()), 20, yL, null); yL += 44;
        agregarCampo(card, "Origen:", texto(orden.getOrigen()), 20, yL, null); yL += 44;
        agregarCampo(card, "Mercancía:", texto(orden.getMercancia()), 20, yL, null); yL += 44;
        agregarCampo(card, "Ruta Referencia:", texto(orden.getRuta()), 20, yL, null); yL += 44;
        JLabel lblServicios = etiqueta("Servicios");
        lblServicios.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblServicios.setBounds(20, yL, 200, 18);
        card.add(lblServicios);
        yL += 20;
        if (orden.getServicios() != null) {
            for (String s : orden.getServicios()) {
                JLabel vineta = valor("•  " + s);
                vineta.setBounds(30, yL, 320, 18);
                card.add(vineta);
                yL += 18;
            }
        }
        yL += 14;
        agregarCampo(card, "Operador:", operador, 20, yL, null);

        // columna derecha
        int yR = 66;
        agregarCampo(card, "Fecha Salida:", fechaSalida, 385, yR, null); yR += 44;
        agregarCampo(card, "Estado de Operación:", estado(orden.getEstado()), 385, yR, NARANJA); yR += 44;
        agregarCampo(card, "Destino:", texto(orden.getDestino()), 385, yR, null); yR += 44;
        agregarCampo(card, "Tiempo Estimado:", texto(orden.getTiempoEstimado()), 385, yR, null); yR += 44;
        agregarCampo(card, "Unidad Requerida:", tipoUnidad, 385, yR, null); yR += 44;
        agregarCampo(card, "Condiciones:", texto(orden.getCondicionesAcordadas()), 385, yR, null); yR += 44;
        agregarCampo(card, "Unidad Seleccionada:", unidad, 385, yR, null); yR += 44;
        agregarCampo(card, "Registrado por:", texto(registro.getRegistradoPor()), 385, yR, null);

        panelPrincipal.add(linea(GRIS_LINEA, 30, 640, 745, 1));
        btnRegresar = boton("Regresar");
        btnRegresar.setBounds(625, 656, 150, 34);
        btnRegresar.addActionListener(this::btnRegresarActionPerformed);
        panelPrincipal.add(btnRegresar);

        setContentPane(panelPrincipal);
    }

    private void agregarCampo(JPanel card, String etiqueta, String valor, int x, int y, Color colorValor) {
        JLabel lbl = etiqueta(etiqueta);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 12));
        lbl.setBounds(x, y, 220, 18);
        card.add(lbl);
        JLabel val = valor(valor);
        val.setFont(new Font("SansSerif", Font.PLAIN, 14));
        val.setToolTipText(valor);
        if (colorValor != null) {
            val.setForeground(colorValor);
        }
        val.setBounds(x, y + 18, 340, 20);
        card.add(val);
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

    // barra naranja: "Orden - Folio: ORD-0201 | Cliente: ..."
    private JPanel barraOrden(String folio, String cliente) {
        JPanel barra = panelRedondo(NARANJA, null, 18);
        barra.setLayout(new BorderLayout());
        barra.setBorder(new EmptyBorder(0, 30, 0, 20));
        JLabel lbl = new JLabel("Orden - Folio: " + folio + "   |   Cliente: " + texto(cliente));
        lbl.setFont(new Font("SansSerif", Font.BOLD, 16));
        lbl.setForeground(Color.WHITE);
        barra.add(lbl, BorderLayout.CENTER);
        return barra;
    }

    // recuadro oscuro con borde verde y palomita: "¡... correctamente!"
    private JPanel aviso(String titulo, String detalle) {
        JPanel aviso = panelRedondo(new Color(40, 40, 40), VERDE, 14);
        aviso.setLayout(new FlowLayout(FlowLayout.LEFT, 12, 6));
        aviso.add(new JLabel(new IconoPalomita()));
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 17));
        lblTitulo.setForeground(Color.WHITE);
        aviso.add(lblTitulo);
        if (detalle != null) {
            JLabel lblDetalle = new JLabel(detalle);
            lblDetalle.setFont(new Font("SansSerif", Font.PLAIN, 12));
            lblDetalle.setForeground(Color.WHITE);
            aviso.add(lblDetalle);
        }
        return aviso;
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

    private JLabel titulo(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 15));
        lbl.setForeground(Color.WHITE);
        return lbl;
    }

    private JLabel etiqueta(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        lbl.setForeground(AMARILLO);
        return lbl;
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

    private static class IconoPalomita implements Icon {

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(VERDE);
            g2.fill(new Ellipse2D.Float(x, y, 26, 26));
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(2.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.drawPolyline(new int[]{x + 7, x + 11, x + 19}, new int[]{y + 13, y + 18, y + 9}, 3);
            g2.dispose();
        }

        @Override
        public int getIconWidth() {
            return 26;
        }

        @Override
        public int getIconHeight() {
            return 26;
        }
    }
}
