/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pantallas.CU03;

import Control.ControlMercanciaTerrestre;
import DTOS.AsignacionOrdenDTO;
import DTOS.OperadorDTO;
import DTOS.OrdenTransporteDTO;
import DTOS.UnidadDTO;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/**
 *
 * @author alex
 */
public class PantallaCambioAsignacion extends JFrame {

    private static final Color FONDO = new Color(56, 56, 56);
    private static final Color PANEL = new Color(44, 44, 44);
    private static final Color NARANJA = new Color(255, 140, 30);
    private static final Color AMARILLO = new Color(240, 220, 0);
    private static final Color GRIS_LINEA = new Color(85, 85, 85);

    private ControlMercanciaTerrestre control;
    private AsignacionOrdenDTO asignacion;
    // opciones que se pueden elegir (sin el operador/unidad que ya tiene la orden)
    private final List<OperadorDTO> opcionesOperador = new ArrayList<>();
    private final List<UnidadDTO> opcionesUnidad = new ArrayList<>();

    private JCheckBox chkCambiarOperador;
    private JCheckBox chkCambiarUnidad;
    private JComboBox<String> cmbOperador;
    private JComboBox<String> cmbUnidad;
    private JTextField txtMotivo;
    private JTextArea txtObservaciones;
    private JButton btnRegresar;
    private JButton btnConfirmar;

    private static final Color COLOR_CAMPO = new Color(66, 66, 66);

    public PantallaCambioAsignacion(ControlMercanciaTerrestre control, AsignacionOrdenDTO asignacion,
            List<OperadorDTO> operadores, List<UnidadDTO> unidades) {
        this.control = control;
        this.asignacion = asignacion;
        if (operadores != null) {
            for (OperadorDTO o : operadores) {
                if (asignacion.getOperador() == null || !o.getIdOperador().equals(asignacion.getOperador().getIdOperador())) {
                    opcionesOperador.add(o);
                }
            }
        }
        if (unidades != null) {
            for (UnidadDTO u : unidades) {
                if (asignacion.getUnidad() == null || !u.getIdUnidad().equals(asignacion.getUnidad().getIdUnidad())) {
                    opcionesUnidad.add(u);
                }
            }
        }
        initComponents();
        this.setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Cambio de Asignacion");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 660);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(null);
        panelPrincipal.setBackground(FONDO);
        panelPrincipal.add(encabezado(control.getNombreUsuario(), 845));

        OrdenTransporteDTO orden = asignacion.getOrden();
        JPanel barra = barraOrden(orden.getFolio(), orden.getCliente());
        barra.setBounds(40, 78, 820, 36);
        panelPrincipal.add(barra);

        // ---- asignación actual
        JPanel panelActual = panelRedondo(PANEL, null, 20);
        panelActual.setLayout(null);
        panelActual.setBounds(40, 128, 295, 285);
        panelPrincipal.add(panelActual);
        JLabel lblActual = titulo("ASIGNACIÓN ACTUAL");
        lblActual.setBounds(20, 14, 260, 24);
        panelActual.add(lblActual);
        panelActual.add(linea(NARANJA, 20, 42, 255, 1));

        String operador = asignacion.getOperador() != null ? asignacion.getOperador().getNombre() : "-";
        String unidad = asignacion.getUnidad() != null ? asignacion.getUnidad().getNombre() + " - " + tipo(asignacion.getUnidad()) : "-";
        String requerida = orden.getTipoUnidad() != null ? orden.getTipoUnidad().getNombre() : "-";
        int y = 54;
        agregarDato(panelActual, "Operador:", operador, 20, y); y += 52;
        agregarDato(panelActual, "Unidad:", unidad, 20, y); y += 52;
        agregarDato(panelActual, "Unidad Requerida:", requerida, 20, y); y += 52;
        agregarDato(panelActual, "Ruta Referencia:", texto(orden.getRuta()), 20, y);
        panelActual.add(linea(NARANJA, 20, 266, 255, 1));

        // ---- nueva asignación
        JPanel panelNueva = panelRedondo(PANEL, null, 20);
        panelNueva.setLayout(null);
        panelNueva.setBounds(350, 128, 510, 285);
        panelPrincipal.add(panelNueva);
        JLabel lblNueva = titulo("NUEVA ASIGNACIÓN");
        lblNueva.setBounds(20, 14, 300, 24);
        panelNueva.add(lblNueva);
        panelNueva.add(linea(NARANJA, 20, 42, 470, 1));

        chkCambiarOperador = check("Cambiar operador");
        chkCambiarOperador.setFont(new Font("SansSerif", Font.BOLD, 12));
        chkCambiarOperador.setBounds(18, 52, 220, 26);
        panelNueva.add(chkCambiarOperador);
        chkCambiarUnidad = check("Cambiar unidad");
        chkCambiarUnidad.setFont(new Font("SansSerif", Font.BOLD, 12));
        chkCambiarUnidad.setBounds(268, 52, 220, 26);
        panelNueva.add(chkCambiarUnidad);

        JLabel lblNuevoOp = etiqueta("Nuevo operador:");
        lblNuevoOp.setBounds(20, 84, 220, 20);
        panelNueva.add(lblNuevoOp);
        cmbOperador = new JComboBox<>();
        for (OperadorDTO o : opcionesOperador) {
            cmbOperador.addItem(o.getNombre() + " - " + o.getDisponibilidad());
        }
        prepararCombo(cmbOperador, opcionesOperador.isEmpty(), "Sin operadores disponibles");
        cmbOperador.setBounds(20, 106, 235, 30);
        panelNueva.add(cmbOperador);

        JLabel lblNuevaUni = etiqueta("Nueva unidad:");
        lblNuevaUni.setBounds(270, 84, 220, 20);
        panelNueva.add(lblNuevaUni);
        cmbUnidad = new JComboBox<>();
        for (UnidadDTO u : opcionesUnidad) {
            cmbUnidad.addItem(u.getNombre() + " - " + tipo(u));
        }
        prepararCombo(cmbUnidad, opcionesUnidad.isEmpty(), "Sin unidades disponibles");
        cmbUnidad.setBounds(270, 106, 220, 30);
        panelNueva.add(cmbUnidad);

        // el combo se activa solo si se marca su casilla
        chkCambiarOperador.addActionListener(e -> cmbOperador.setEnabled(chkCambiarOperador.isSelected() && !opcionesOperador.isEmpty()));
        chkCambiarUnidad.addActionListener(e -> cmbUnidad.setEnabled(chkCambiarUnidad.isSelected() && !opcionesUnidad.isEmpty()));

        JLabel lblMotivo = etiqueta("Motivo del cambio:");
        lblMotivo.setBounds(20, 144, 300, 20);
        panelNueva.add(lblMotivo);
        txtMotivo = new JTextField();
        estiloCampo(txtMotivo);
        txtMotivo.setBounds(20, 166, 470, 30);
        panelNueva.add(txtMotivo);

        JLabel lblObs = etiqueta("Observaciones:");
        lblObs.setBounds(20, 202, 300, 20);
        panelNueva.add(lblObs);
        txtObservaciones = new JTextArea();
        txtObservaciones.setLineWrap(true);
        txtObservaciones.setWrapStyleWord(true);
        estiloCampo(txtObservaciones);
        JScrollPane scrollObs = new JScrollPane(txtObservaciones);
        scrollObs.setBorder(null);
        scrollObs.setBounds(20, 224, 470, 44);
        panelNueva.add(scrollObs);
        panelNueva.add(linea(NARANJA, 20, 274, 470, 1));

        // ---- registro del cambio
        JPanel panelRegistro = panelRedondo(PANEL, null, 20);
        panelRegistro.setLayout(null);
        panelRegistro.setBounds(50, 426, 800, 90);
        panelPrincipal.add(panelRegistro);
        JLabel lblRegistro = titulo("REGISTRO DEL CAMBIO");
        lblRegistro.setBounds(20, 10, 300, 24);
        panelRegistro.add(lblRegistro);
        panelRegistro.add(linea(NARANJA, 20, 38, 760, 1));
        String ahora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy - hh:mm a", Locale.US));
        agregarDato(panelRegistro, "Realizado por:", control.getNombreUsuario(), 20, 44);
        agregarDato(panelRegistro, "Fecha y hora:", ahora, 430, 44);

        // ---- botones
        btnRegresar = boton("Regresar");
        btnRegresar.setBounds(50, 532, 145, 32);
        btnRegresar.addActionListener(this::btnRegresarActionPerformed);
        panelPrincipal.add(btnRegresar);

        btnConfirmar = boton("Confirmar Cambio");
        btnConfirmar.setBounds(680, 532, 180, 32);
        btnConfirmar.addActionListener(this::btnConfirmarActionPerformed);
        panelPrincipal.add(btnConfirmar);

        panelPrincipal.add(linea(NARANJA, 40, 580, 820, 1));
        setContentPane(panelPrincipal);
    }

    private void prepararCombo(JComboBox<String> cmb, boolean vacio, String textoVacio) {
        if (vacio) {
            cmb.addItem(textoVacio);
        }
        cmb.setEnabled(false);
        cmb.setFont(new Font("SansSerif", Font.PLAIN, 12));
        cmb.setBackground(COLOR_CAMPO);
        cmb.setForeground(Color.WHITE);
    }

    private String tipo(UnidadDTO unidad) {
        return unidad.getTipoUnidad() != null ? unidad.getTipoUnidad().getNombre() : "-";
    }

    private void agregarDato(JPanel panel, String etiqueta, String valor, int x, int y) {
        JLabel lbl = etiqueta(etiqueta);
        lbl.setBounds(x, y, 250, 20);
        panel.add(lbl);
        JLabel val = valor(valor);
        val.setBounds(x, y + 20, 330, 20);
        panel.add(val);
    }

    private void estiloCampo(JComponent campo) {
        campo.setBackground(COLOR_CAMPO);
        campo.setForeground(Color.WHITE);
        campo.setFont(new Font("SansSerif", Font.PLAIN, 12));
        campo.setBorder(new EmptyBorder(4, 10, 4, 10));
        if (campo instanceof JTextField) {
            ((JTextField) campo).setCaretColor(Color.WHITE);
        } else if (campo instanceof JTextArea) {
            ((JTextArea) campo).setCaretColor(Color.WHITE);
        }
    }

    private void btnRegresarActionPerformed(ActionEvent evt) {
        control.regresarAVerificacion();
    }

    // manda null en lo que no se quiere cambiar; el gestor valida que haya algo y que tenga motivo
    private void btnConfirmarActionPerformed(ActionEvent evt) {
        OperadorDTO nuevoOperador = null;
        if (chkCambiarOperador.isSelected() && !opcionesOperador.isEmpty()) {
            nuevoOperador = opcionesOperador.get(cmbOperador.getSelectedIndex());
        }
        UnidadDTO nuevaUnidad = null;
        if (chkCambiarUnidad.isSelected() && !opcionesUnidad.isEmpty()) {
            nuevaUnidad = opcionesUnidad.get(cmbUnidad.getSelectedIndex());
        }
        control.confirmarCambioAsignacion(nuevoOperador, nuevaUnidad, txtMotivo.getText().trim(), txtObservaciones.getText().trim());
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

    // casilla cuadrada: oscura sin marcar, naranja con palomita blanca al marcar
    private JCheckBox check(String texto) {
        JCheckBox chk = new JCheckBox(texto);
        chk.setIcon(new IconoCasilla(false));
        chk.setSelectedIcon(new IconoCasilla(true));
        chk.setIconTextGap(12);
        chk.setOpaque(false);
        chk.setForeground(Color.WHITE);
        chk.setFont(new Font("SansSerif", Font.PLAIN, 13));
        chk.setFocusPainted(false);
        chk.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return chk;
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

    private static class IconoCasilla implements Icon {

        private final boolean marcada;

        IconoCasilla(boolean marcada) {
            this.marcada = marcada;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (marcada) {
                g2.setColor(NARANJA);
                g2.fill(new RoundRectangle2D.Float(x, y, 18, 18, 5, 5));
                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(2.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.drawPolyline(new int[]{x + 4, x + 8, x + 14}, new int[]{y + 9, y + 13, y + 5}, 3);
            } else {
                g2.setColor(new Color(30, 30, 30));
                g2.fill(new RoundRectangle2D.Float(x, y, 18, 18, 5, 5));
                g2.setColor(GRIS_LINEA);
                g2.draw(new RoundRectangle2D.Float(x, y, 17, 17, 5, 5));
            }
            g2.dispose();
        }

        @Override
        public int getIconWidth() {
            return 18;
        }

        @Override
        public int getIconHeight() {
            return 18;
        }
    }
}
