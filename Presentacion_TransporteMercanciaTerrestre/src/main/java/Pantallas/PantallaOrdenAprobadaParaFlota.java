/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pantallas;

import Control.ControlMercanciaTerrestre;
import DTOS.AsignacionOrdenDTO;
import DTOS.OrdenTransporteDTO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.geom.RoundRectangle2D;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
/**
 *
 * @author Jaime
 */
public class PantallaOrdenAprobadaParaFlota extends JFrame {

    private ControlMercanciaTerrestre control;
    private AsignacionOrdenDTO asignacion;

    private JButton btnRegresar;

    private static final Color COLOR_FONDO = new Color(54, 54, 54);
    private static final Color COLOR_PANEL_CARD = new Color(42, 42, 42);
    private static final Color COLOR_NARANJA = new Color(255, 130, 28);
    private static final Color COLOR_VERDE_BADGE = new Color(0, 160, 20);
    private static final Color COLOR_AMARILLO_ETIQUETA = new Color(245, 210, 40);

    private final DecimalFormat df = new DecimalFormat("$#,##0.00", new DecimalFormatSymbols(Locale.US));
    private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public PantallaOrdenAprobadaParaFlota(ControlMercanciaTerrestre control, AsignacionOrdenDTO asignacion) {
        this.control = control;
        this.asignacion = asignacion;
        initComponents();
        this.setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Orden Aprobada Para Flota");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(940, 760);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(null);
        panelPrincipal.setBackground(COLOR_FONDO);

        OrdenTransporteDTO orden = asignacion.getOrden();

        // encabezado de la orden
        JPanel panelOrden = crearPanelRedondo(COLOR_NARANJA, 18);
        panelOrden.setBounds(30, 20, 875, 40);
        panelOrden.setLayout(new GridBagLayout());
        JLabel lblOrden = new JLabel("Orden - Folio: " + orden.getFolio() + "  |  Cliente: " + valor(orden.getCliente()));
        lblOrden.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblOrden.setForeground(Color.WHITE);
        panelOrden.add(lblOrden);
        panelPrincipal.add(panelOrden);

        // insignia verde
        JPanel panelBadge = crearPanelRedondo(COLOR_VERDE_BADGE, 12);
        panelBadge.setBounds(30, 75, 875, 30);
        panelBadge.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 4));
        JLabel lblBadge = new JLabel("✔  ¡Orden Asignada Correctamente!");
        lblBadge.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblBadge.setForeground(Color.WHITE);
        panelBadge.add(lblBadge);
        panelPrincipal.add(panelBadge);

        // tarjeta de resumen
        JPanel card = crearPanelRedondo(COLOR_PANEL_CARD, 16);
        card.setLayout(null);
        card.setBounds(30, 120, 875, 470);

        JLabel lblTituloCard = new JLabel("RESUMEN DE LA ORDEN");
        lblTituloCard.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblTituloCard.setForeground(Color.WHITE);
        lblTituloCard.setBounds(20, 15, 350, 22);
        card.add(lblTituloCard);

        JSeparator sep = new JSeparator();
        sep.setBounds(20, 42, 835, 2);
        sep.setForeground(new Color(80, 80, 80));
        card.add(sep);

        String fechaSalida = orden.getFechaSalida() != null ? orden.getFechaSalida().format(formato) : "-";
        String tipoUnidad = orden.getTipoUnidad() != null ? orden.getTipoUnidad().getNombre() : "-";
        String unidad = asignacion.getUnidad() != null ? asignacion.getUnidad().getNombre() : "-";
        String operador = asignacion.getOperador() != null ? asignacion.getOperador().getNombre() : "-";

        // columna izquierda
        int yL = 55;
        agregarCampo(card, "Folio de Orden:", "#" + orden.getFolio(), 20, yL); yL += 45;
        agregarCampo(card, "Cliente:", valor(orden.getCliente()), 20, yL); yL += 45;
        agregarCampo(card, "Origen:", valor(orden.getOrigen()), 20, yL); yL += 45;
        agregarCampo(card, "Mercancía:", valor(orden.getMercancia()), 20, yL); yL += 45;
        agregarCampo(card, "Ruta Referencia:", valor(orden.getRuta()), 20, yL); yL += 45;

        JLabel lblServicios = new JLabel("Servicios");
        lblServicios.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblServicios.setForeground(COLOR_AMARILLO_ETIQUETA);
        lblServicios.setBounds(20, yL, 200, 18);
        card.add(lblServicios);
        yL += 20;
        if (orden.getServicios() != null) {
            for (String s : orden.getServicios()) {
                agregarVineta(card, s, 30, yL);
                yL += 20;
            }
        }
        yL += 10;
        agregarCampo(card, "Operador:", operador, 20, yL);

        // columna derecha
        int yR = 55;
        agregarCampo(card, "Fecha Salida:", fechaSalida, 440, yR); yR += 45;
        agregarCampo(card, "Estado de Operación:", valor(orden.getEstado()), 440, yR); yR += 45;
        agregarCampo(card, "Destino:", valor(orden.getDestino()), 440, yR); yR += 45;
        agregarCampo(card, "Tiempo Estimado:", valor(orden.getTiempoEstimado()), 440, yR); yR += 45;
        agregarCampo(card, "Unidad Requerida:", tipoUnidad, 440, yR); yR += 45;
        agregarCampo(card, "Condiciones:", valor(orden.getCondicionesAcordadas()), 440, yR); yR += 45;
        agregarCampo(card, "Unidad Seleccionada:", unidad, 440, yR);

        panelPrincipal.add(card);

        // total
        JLabel lblTotalTag = new JLabel("Total Autorizado (Con IVA):");
        lblTotalTag.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTotalTag.setForeground(COLOR_AMARILLO_ETIQUETA);
        lblTotalTag.setBounds(30, 605, 320, 30);
        panelPrincipal.add(lblTotalTag);

        JLabel lblTotalVal = new JLabel(df.format(orden.getImporteAutorizado()));
        lblTotalVal.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTotalVal.setForeground(Color.WHITE);
        lblTotalVal.setHorizontalAlignment(SwingConstants.RIGHT);
        lblTotalVal.setBounds(650, 605, 255, 30);
        panelPrincipal.add(lblTotalVal);

        btnRegresar = crearBoton("Regresar");
        btnRegresar.setBounds(765, 660, 140, 38);
        btnRegresar.addActionListener(this::btnRegresarActionPerformed);
        panelPrincipal.add(btnRegresar);

        setContentPane(panelPrincipal);
    }

    private void agregarCampo(JPanel card, String etiqueta, String valor, int x, int y) {
        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 12));
        lbl.setForeground(COLOR_AMARILLO_ETIQUETA);
        lbl.setBounds(x, y, 200, 18);
        card.add(lbl);

        JLabel val = new JLabel(valor);
        val.setFont(new Font("SansSerif", Font.PLAIN, 13));
        val.setForeground(Color.WHITE);
        val.setBounds(x, y + 18, 400, 20);
        card.add(val);
    }

    private void agregarVineta(JPanel card, String texto, int x, int y) {
        JLabel lbl = new JLabel("•  " + texto);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lbl.setForeground(Color.WHITE);
        lbl.setBounds(x, y, 350, 18);
        card.add(lbl);
    }

    private String valor(String texto) {
        return texto == null || texto.isBlank() ? "-" : texto;
    }

    private JPanel crearPanelRedondo(Color color, int radio) {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), radio, radio));
                g2.dispose();
            }
        };
        panel.setOpaque(false);
        return panel;
    }

    private JButton crearBoton(String texto) {
        JButton btn = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(COLOR_NARANJA);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 16, 16));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void btnRegresarActionPerformed(ActionEvent evt) {
        control.irAMenuClientes();
    }
}
