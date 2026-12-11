/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pantallas.CU03;

import Control.ControlMercanciaTerrestre;
import DTOS.AsignacionOrdenDTO;
import DTOS.CambioAsignacionDTO;
import DTOS.OrdenTransporteDTO;
import DTOS.RegistroSalidaDTO;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/**
 *
 * @author alex
 */
public class PantallaVerificacion extends JFrame {

    private static final Color FONDO = new Color(56, 56, 56);
    private static final Color PANEL = new Color(44, 44, 44);
    private static final Color NARANJA = new Color(255, 140, 30);
    private static final Color AMARILLO = new Color(240, 220, 0);
    private static final Color VERDE = new Color(20, 150, 40);
    private static final Color GRIS_LINEA = new Color(85, 85, 85);
    private static final Color OLIVO = new Color(85, 78, 20);

    private ControlMercanciaTerrestre control;
    private AsignacionOrdenDTO asignacion;
    private List<CambioAsignacionDTO> historial;
    private final boolean actualizada;

    private JCheckBox chkMercanciaCoincide;
    private JCheckBox chkCantidadCorrecta;
    private JCheckBox chkCondicionesVerificadas;
    private JCheckBox chkOperadorPresente;
    private JCheckBox chkUnidadCorrecta;
    private JCheckBox chkMercanciaCargada;
    private JButton btnCambiarAsignacion;
    private JButton btnRegresar;
    private JButton btnRegistrarSalida;

    private final DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private final DateTimeFormatter formatoFechaHora = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public PantallaVerificacion(ControlMercanciaTerrestre control, AsignacionOrdenDTO asignacion, List<CambioAsignacionDTO> historial) {
        this(control, asignacion, historial, false);
    }

    // la usa PantallaVerificacionActualizada para enseñar el aviso verde y los "Modificado"
    protected PantallaVerificacion(ControlMercanciaTerrestre control, AsignacionOrdenDTO asignacion,
            List<CambioAsignacionDTO> historial, boolean actualizada) {
        this.control = control;
        this.asignacion = asignacion;
        this.historial = historial != null ? historial : new ArrayList<>();
        this.actualizada = actualizada;
        initComponents();
        this.setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle(actualizada ? "Verificacion Actualizada" : "Verificacion");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        int extra = actualizada ? 50 : 0;
        setSize(900, 745 + extra);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(null);
        panelPrincipal.setBackground(FONDO);
        panelPrincipal.add(encabezado(control.getNombreUsuario(), 845));

        OrdenTransporteDTO orden = asignacion.getOrden();
        JPanel barra = barraOrden(orden.getFolio(), orden.getCliente());
        barra.setBounds(60, 78, 780, 36);
        panelPrincipal.add(barra);

        if (actualizada) {
            JPanel aviso = aviso("¡Asignación actualizada correctamente!", "Ya puede continuar con la verificación");
            aviso.setBounds(60, 124, 780, 40);
            panelPrincipal.add(aviso);
        }

        // ---- datos del servicio + checklist
        JPanel panelDatos = panelRedondo(PANEL, null, 20);
        panelDatos.setLayout(null);
        panelDatos.setBounds(60, 128 + extra, 780, 302);
        panelPrincipal.add(panelDatos);

        JLabel lblDatos = titulo("DATOS DEL SERVICIO");
        lblDatos.setHorizontalAlignment(SwingConstants.CENTER);
        lblDatos.setBounds(0, 10, 430, 24);
        panelDatos.add(lblDatos);
        JLabel lblChecklist = titulo("CHECKLIST DE VERIFICACIÓN");
        lblChecklist.setHorizontalAlignment(SwingConstants.CENTER);
        lblChecklist.setBounds(430, 10, 350, 24);
        panelDatos.add(lblChecklist);
        panelDatos.add(linea(NARANJA, 0, 40, 780, 1));
        panelDatos.add(linea(GRIS_LINEA, 430, 55, 1, 225));

        String operador = asignacion.getOperador() != null ? asignacion.getOperador().getNombre() : "-";
        String unidad = asignacion.getUnidad() != null ? asignacion.getUnidad().getNombre() : "-";
        String salida = orden.getFechaSalida() != null ? orden.getFechaSalida().format(formatoFecha) : "-";
        int y = 54;
        agregarDato(panelDatos, "Origen:", texto(orden.getOrigen()), y, false); y += 26;
        agregarDato(panelDatos, "Destino:", texto(orden.getDestino()), y, false); y += 26;
        agregarDato(panelDatos, "Mercancía:", texto(orden.getMercancia()), y, false); y += 26;
        agregarDato(panelDatos, "Operador:", operador, y, actualizada && seModifico("Operador")); y += 26;
        agregarDato(panelDatos, "Unidad:", unidad, y, actualizada && seModifico("Unidad")); y += 26;
        agregarDato(panelDatos, "Condiciones:", texto(orden.getCondicionesAcordadas()), y, false); y += 26;
        agregarDato(panelDatos, "Tiempo Estimado:", texto(orden.getTiempoEstimado()), y, false); y += 26;
        agregarDato(panelDatos, "Fecha de salida:", salida, y, false); y += 26;
        agregarDato(panelDatos, "Estado Actual:", estado(orden.getEstado()), y, false);

        chkMercanciaCoincide = check("Mercancía coincide con la orden");
        chkCantidadCorrecta = check("Cantidad de mercancía correcta");
        chkCondicionesVerificadas = check("Condiciones de la carga verificadas");
        chkOperadorPresente = check("Operador presente y correcto");
        chkUnidadCorrecta = check("Unidad correcta y en buen estado");
        chkMercanciaCargada = check("Mercancía cargada en la unidad");
        JCheckBox[] checks = {chkMercanciaCoincide, chkCantidadCorrecta, chkCondicionesVerificadas,
            chkOperadorPresente, chkUnidadCorrecta, chkMercanciaCargada};
        int yc = 54;
        for (JCheckBox chk : checks) {
            chk.setBounds(470, yc, 300, 26);
            panelDatos.add(chk);
            yc += 33;
        }

        btnCambiarAsignacion = boton("Cambiar Operador / Unidad");
        btnCambiarAsignacion.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnCambiarAsignacion.setBounds(480, 256, 230, 30);
        btnCambiarAsignacion.addActionListener(this::btnCambiarAsignacionActionPerformed);
        panelDatos.add(btnCambiarAsignacion);
        panelDatos.add(linea(NARANJA, 0, 299, 780, 1));

        // ---- historial de cambios
        JPanel panelHistorial = panelRedondo(PANEL, null, 20);
        panelHistorial.setLayout(null);
        panelHistorial.setBounds(60, 442 + extra, 780, 180);
        panelPrincipal.add(panelHistorial);

        JLabel lblHistorial = titulo("HISTORIAL DE CAMBIOS");
        lblHistorial.setBounds(25, 8, 400, 24);
        panelHistorial.add(lblHistorial);
        panelHistorial.add(linea(GRIS_LINEA, 0, 36, 780, 1));

        String[] columnas = {"Fecha/Hora", "Campo", "Anterior", "Nuevo", "Motivo", "Realizado por"};
        for (int i = 0; i < columnas.length; i++) {
            JLabel lbl = etiqueta(columnas[i]);
            lbl.setHorizontalAlignment(SwingConstants.CENTER);
            lbl.setBounds(10 + i * 127, 42, 127, 22);
            panelHistorial.add(lbl);
        }
        panelHistorial.add(linea(NARANJA, 0, 68, 780, 1));

        JPanel filas = new JPanel(null);
        filas.setOpaque(false);
        int yf = 0;
        for (CambioAsignacionDTO c : historial) {
            String fecha = c.getFechaHora() != null ? c.getFechaHora().format(formatoFechaHora) : "-";
            String[] datos = {fecha, c.getCampo(), texto(c.getValorAnterior()), texto(c.getValorNuevo()),
                texto(c.getMotivo()), texto(c.getRealizadoPor())};
            for (int i = 0; i < datos.length; i++) {
                JLabel lbl = valor(datos[i]);
                lbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
                lbl.setHorizontalAlignment(SwingConstants.CENTER);
                lbl.setToolTipText(datos[i]);
                lbl.setBounds(i * 127, yf + 4, 125, 20);
                filas.add(lbl);
            }
            filas.add(linea(GRIS_LINEA, 0, yf + 28, 762, 1));
            yf += 30;
        }
        filas.setPreferredSize(new Dimension(762, Math.max(yf, 1)));
        JScrollPane scroll = new JScrollPane(filas);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);
        scroll.setBounds(10, 72, 765, 100);
        panelHistorial.add(scroll);

        // ---- botones
        btnRegresar = boton("Regresar");
        btnRegresar.setBounds(75, 636 + extra, 150, 32);
        btnRegresar.addActionListener(this::btnRegresarActionPerformed);
        panelPrincipal.add(btnRegresar);

        btnRegistrarSalida = boton("Registrar Salida");
        btnRegistrarSalida.setBounds(660, 636 + extra, 175, 32);
        btnRegistrarSalida.addActionListener(this::btnRegistrarSalidaActionPerformed);
        panelPrincipal.add(btnRegistrarSalida);

        panelPrincipal.add(linea(NARANJA, 40, 682 + extra, 820, 1));
        setContentPane(panelPrincipal);
    }

    // ¿hay algún cambio de ese campo en el historial?
    private boolean seModifico(String campo) {
        for (CambioAsignacionDTO c : historial) {
            if (campo.equals(c.getCampo())) {
                return true;
            }
        }
        return false;
    }

    private void agregarDato(JPanel panel, String etiqueta, String valor, int y, boolean modificado) {
        JLabel lbl = etiqueta(etiqueta);
        lbl.setBounds(30, y, 130, 20);
        JLabel val = valor(valor);
        val.setToolTipText(valor);
        val.setBounds(160, y, modificado ? 145 : 255, 20);
        if (modificado) {
            // renglón resaltado con la etiqueta amarilla "Modificado"
            JPanel resaltado = panelRedondo(OLIVO, null, 22);
            resaltado.setLayout(null);
            resaltado.setBounds(15, y - 2, 400, 24);
            JPanel pastilla = panelRedondo(AMARILLO, null, 16);
            pastilla.setLayout(new GridBagLayout());
            pastilla.setBounds(305, 3, 88, 18);
            JLabel txt = new JLabel("Modificado");
            txt.setFont(new Font("SansSerif", Font.BOLD, 11));
            txt.setForeground(Color.BLACK);
            pastilla.add(txt);
            resaltado.add(pastilla);
            lbl.setBounds(15, 2, 130, 20);
            val.setBounds(145, 2, 155, 20);
            resaltado.add(lbl);
            resaltado.add(val);
            panel.add(resaltado);
            return;
        }
        panel.add(lbl);
        panel.add(val);
    }

    private void btnCambiarAsignacionActionPerformed(ActionEvent evt) {
        control.irACambioAsignacion();
    }

    private void btnRegresarActionPerformed(ActionEvent evt) {
        control.regresarAOrdenesListas();
    }

    // la pantalla solo junta lo que marcó el usuario; el gestor valida que esté completo
    private void btnRegistrarSalidaActionPerformed(ActionEvent evt) {
        RegistroSalidaDTO registro = new RegistroSalidaDTO();
        registro.setMercanciaCoincide(chkMercanciaCoincide.isSelected());
        registro.setCantidadCorrecta(chkCantidadCorrecta.isSelected());
        registro.setCondicionesVerificadas(chkCondicionesVerificadas.isSelected());
        registro.setOperadorPresente(chkOperadorPresente.isSelected());
        registro.setUnidadCorrecta(chkUnidadCorrecta.isSelected());
        registro.setMercanciaCargada(chkMercanciaCargada.isSelected());
        control.registrarSalida(registro);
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
