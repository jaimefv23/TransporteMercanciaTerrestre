/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pantallas;

import Control.ControlMercanciaTerrestre;
import javax.swing.JFrame;
import DTOS.PuntoTrasladoDTO;
import DTOS.RutaDTO;
import DTOS.SolicitudTransporteDTO;
import Simuladores.CiudadesSonora;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.geom.Point2D;
import java.awt.geom.QuadCurve2D;
import java.awt.geom.RoundRectangle2D;
import java.util.Locale;
import java.util.List;
/**
 *
 * @author Jaime
 */
public class PantallaEstimacionRuta extends JFrame {
    
    private ControlMercanciaTerrestre control;
    private SolicitudTransporteDTO solicitud;
    private RutaDTO rutaA;
    private RutaDTO rutaB;
    private JPanel mapaA;
    private JPanel mapaB;

    private JCheckBox chkRutaA;
    private JCheckBox chkRutaB;

    private JButton btnRegresar;
    private JButton btnConfirmar;

    private String ciudadOrigen = "Cd. Obregón";
    private String ciudadDestino = "Hermosillo";

    private static final Color COLOR_FONDO = new Color(54, 54, 54);
    private static final Color COLOR_PANEL_INTERNO = new Color(42, 42, 42);
    private static final Color COLOR_MAPA_FONDO = new Color(30, 30, 30);
    private static final Color COLOR_NARANJA = new Color(255, 130, 28);
    private static final Color COLOR_BADGE_FOLIO = new Color(90, 90, 90);
    private static final Color COLOR_RED_NODE = new Color(230, 80, 80);
    private static final Color COLOR_GREEN_NODE = new Color(110, 210, 70);

    public PantallaEstimacionRuta(ControlMercanciaTerrestre control, SolicitudTransporteDTO solicitud, List<RutaDTO> rutas, String rutaSeleccionada) {
        this.control = control;
        this.solicitud = solicitud;
        this.rutaA = rutas != null && !rutas.isEmpty() ? rutas.get(0) : null;
        this.rutaB = rutas != null && rutas.size() > 1 ? rutas.get(1) : null;
        extraerCiudades();
        initComponents();
        seleccionarRuta("B".equalsIgnoreCase(rutaSeleccionada) && rutaB != null ? "B" : "A");
        this.setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("EstimacionRuta");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(940, 780);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(null);
        panelPrincipal.setBackground(COLOR_FONDO);

        // Banner Superior
        JPanel panelBanner = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(COLOR_NARANJA);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 20, 20));
                g2.dispose();
            }
        };
        panelBanner.setOpaque(false);
        panelBanner.setBounds(30, 15, 880, 50);
        panelBanner.setLayout(new GridBagLayout());

        JLabel lblTituloGeneral = new JLabel("Selección De Ruta");
        lblTituloGeneral.setFont(new Font("Monospaced", Font.BOLD | Font.ITALIC, 22));
        lblTituloGeneral.setForeground(Color.WHITE);
        panelBanner.add(lblTituloGeneral);
        panelPrincipal.add(panelBanner);

        // Badge Folio
        JPanel panelFolio = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(COLOR_BADGE_FOLIO);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
                g2.dispose();
            }
        };
        panelFolio.setOpaque(false);
        panelFolio.setBounds(25, 78, 885, 32);
        panelFolio.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 6));

        String folioStr = (solicitud != null && solicitud.getFolio() != null) ? solicitud.getFolio() : "SOL-205";
        JLabel lblFolio = new JLabel("Folio Solicitud: " + folioStr);
        lblFolio.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblFolio.setForeground(Color.WHITE);
        panelFolio.add(lblFolio);
        panelPrincipal.add(panelFolio);

        // ═════════════════════════════════════════════════════════════════
        // RUTA A (IZQUIERDA)
        // ═════════════════════════════════════════════════════════════════
        JLabel lblTituloRutaA = new JLabel("Ruta De Referencia (A)");
        lblTituloRutaA.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblTituloRutaA.setForeground(Color.WHITE);
        lblTituloRutaA.setBounds(50, 125, 175, 25);
        panelPrincipal.add(lblTituloRutaA);

        chkRutaA = new JCheckBox("", true);
        chkRutaA.setOpaque(false);
        chkRutaA.setBounds(225, 126, 25, 25);
        chkRutaA.addActionListener(e -> seleccionarRuta("A"));
        panelPrincipal.add(chkRutaA);

        mapaA = createMapCanvas(rutaA, false, chkRutaA);
        mapaA.setBounds(40, 155, 410, 280);
        panelPrincipal.add(mapaA);

        JPanel infoA = createInfoPanel(distanciaDe(rutaA), tiempoDe(rutaA), rutaA != null ? "Federal / Autopista" : "-");
        infoA.setBounds(40, 445, 410, 70);
        panelPrincipal.add(infoA);

        // ═════════════════════════════════════════════════════════════════
        // RUTA B (DERECHA)
        // ═════════════════════════════════════════════════════════════════
        JLabel lblTituloRutaB = new JLabel("Ruta De Alternativa (B)");
        lblTituloRutaB.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblTituloRutaB.setForeground(Color.WHITE);
        lblTituloRutaB.setBounds(500, 125, 175, 25);
        panelPrincipal.add(lblTituloRutaB);

        chkRutaB = new JCheckBox("", false);
        chkRutaB.setOpaque(false);
        chkRutaB.setBounds(675, 126, 25, 25);
        chkRutaB.setEnabled(rutaB != null);
        chkRutaB.addActionListener(e -> seleccionarRuta("B"));
        panelPrincipal.add(chkRutaB);

        // si la API no regresó ruta B, el mapa B se queda vacío
        mapaB = createMapCanvas(rutaB, true, chkRutaB);
        mapaB.setBounds(490, 155, 410, 280);
        panelPrincipal.add(mapaB);

        JPanel infoB = createInfoPanel(distanciaDe(rutaB), tiempoDe(rutaB), rutaB != null ? "Federal / Autopista" : "-");
        infoB.setBounds(490, 445, 410, 70);
        panelPrincipal.add(infoB);

        // ═════════════════════════════════════════════════════════════════
        // BOTONES INFERIORES
        // ═════════════════════════════════════════════════════════════════
        btnRegresar = new JButton("Regresar") {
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
        btnRegresar.setBounds(45, 630, 110, 34);
        btnRegresar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnRegresar.setForeground(Color.WHITE);
        btnRegresar.setContentAreaFilled(false);
        btnRegresar.setBorderPainted(false);
        btnRegresar.setFocusPainted(false);
        btnRegresar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRegresar.addActionListener(this::btnRegresarActionPerformed);
        panelPrincipal.add(btnRegresar);

        btnConfirmar = new JButton("Confirmar y Comenzar Elegir Unidad") {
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
        btnConfirmar.setBounds(610, 630, 285, 34);
        btnConfirmar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnConfirmar.setForeground(Color.WHITE);
        btnConfirmar.setContentAreaFilled(false);
        btnConfirmar.setBorderPainted(false);
        btnConfirmar.setFocusPainted(false);
        btnConfirmar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnConfirmar.addActionListener(this::btnConfirmarActionPerformed);
        panelPrincipal.add(btnConfirmar);

        setContentPane(panelPrincipal);
    }

    private void seleccionarRuta(String opcion) {
        if ("A".equals(opcion) || rutaB == null) {
            chkRutaA.setSelected(true);
            chkRutaB.setSelected(false);
            control.seleccionarRuta("A");
        } else {
            chkRutaA.setSelected(false);
            chkRutaB.setSelected(true);
            control.seleccionarRuta("B");
        }   
        if (mapaA != null && mapaB != null) {
            mapaA.repaint();
            mapaB.repaint();
        }
    }

    private JPanel createMapCanvas(RutaDTO ruta, boolean alternativa, JCheckBox chk) {
        JPanel mapa = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int w = getWidth();
                int h = getHeight();

                // Fondo panel mapa
                g2.setColor(COLOR_MAPA_FONDO);
                g2.fill(new RoundRectangle2D.Float(0, 0, w, h, 16, 16));

                // Rejilla de mapa
                g2.setColor(new Color(50, 50, 50));
                for (int x = 50; x < w; x += 60) {
                    g2.drawLine(x, 0, x, h);
                }
                for (int y = 50; y < h; y += 60) {
                    g2.drawLine(0, y, w, y);
                }

                // Círculos concéntricos de radar
                g2.setColor(new Color(60, 60, 60));
                g2.drawOval(w / 2 - 120, h / 2 - 100, 240, 200);
                g2.drawOval(w / 2 - 80, h / 2 - 70, 160, 140);

                if (ruta == null) {
                    // mapa vacío: no hay ruta alternativa
                    g2.setFont(new Font("SansSerif", Font.BOLD, 12));
                    g2.setColor(new Color(120, 120, 120));
                    String texto = "Sin ruta alternativa";
                    int tx = (w - g2.getFontMetrics().stringWidth(texto)) / 2;
                    g2.drawString(texto, tx, h / 2 + 4);
                    g2.dispose();
                    return;
                }

                Point2D[] puntos = ubicarPuntos(w, h);
                Point2D o = puntos[0];
                Point2D d = puntos[1];

                // Curva de la ruta: un poco curva para A, con rodeo al otro lado para B
                double mx = (o.getX() + d.getX()) / 2;
                double my = (o.getY() + d.getY()) / 2;
                double dx = d.getX() - o.getX();
                double dy = d.getY() - o.getY();
                double largo = Math.max(1, Math.hypot(dx, dy));
                double factor = alternativa ? -0.45 : 0.15;
                double cx = mx + (-dy / largo) * largo * factor;
                double cy = my + (dx / largo) * largo * factor;
                QuadCurve2D curva = new QuadCurve2D.Double(o.getX(), o.getY(), cx, cy, d.getX(), d.getY());

                // Sombra de "carretera" y línea punteada encima
                g2.setStroke(new BasicStroke(9, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.setColor(new Color(70, 70, 70));
                g2.draw(curva);
                Stroke dashed = new BasicStroke(3, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, new float[]{6}, 0);
                g2.setStroke(dashed);
                g2.setColor(COLOR_NARANJA);
                g2.draw(curva);

                // Etiqueta con km y horas a la mitad de la curva
                double px = 0.25 * o.getX() + 0.5 * cx + 0.25 * d.getX();
                double py = 0.25 * o.getY() + 0.5 * cy + 0.25 * d.getY();
                String datos = String.format(Locale.US, "%.1f km · %s", ruta.getDistanciaKm(),
                        ruta.getTiempoEstimado() != null ? ruta.getTiempoEstimado() : "-");
                drawNodeLabel(g2, datos, (int) px - 40, (int) py - 9, w, h);

                // Puntos de origen y destino
                drawMapNode(g2, (int) o.getX(), (int) o.getY(), COLOR_RED_NODE);
                drawNodeLabel(g2, "A — " + ciudadOrigen, (int) o.getX() - 45, (int) o.getY() + 12, w, h);
                drawMapNode(g2, (int) d.getX(), (int) d.getY(), COLOR_GREEN_NODE);
                drawNodeLabel(g2, "B — " + ciudadDestino, (int) d.getX() - 45, (int) d.getY() - 30, w, h);

                // Borde naranja si esta ruta es la seleccionada
                if (chk.isSelected()) {
                    g2.setStroke(new BasicStroke(2));
                    g2.setColor(COLOR_NARANJA);
                    g2.draw(new RoundRectangle2D.Float(1, 1, w - 3, h - 3, 16, 16));
                }
                g2.dispose();
            }
        };
        mapa.setOpaque(false);
        return mapa;
    }
    
    private Point2D[] ubicarPuntos(int w, int h) {
        double margenX = 70;
        double margenY = 50;
        double[] co = CiudadesSonora.coordenadas(ciudadOrigen);
        double[] cd = CiudadesSonora.coordenadas(ciudadDestino);
        if (co == null || cd == null || (co[0] == cd[0] && co[1] == cd[1])) {
            return new Point2D[]{new Point2D.Double(margenX + 20, h - margenY - 10), new Point2D.Double(w - margenX - 20, margenY + 20)};
        }
        double latMedia = Math.toRadians((co[0] + cd[0]) / 2);
        double dx = (cd[1] - co[1]) * Math.cos(latMedia);
        double dy = -(cd[0] - co[0]);
        double escalaX = Math.abs(dx) < 1e-6 ? Double.MAX_VALUE : (w - 2 * margenX) / Math.abs(dx);
        double escalaY = Math.abs(dy) < 1e-6 ? Double.MAX_VALUE : (h - 2 * margenY) / Math.abs(dy);
        double escala = Math.min(escalaX, escalaY);
        double cx = w / 2.0;
        double cy = h / 2.0;
        return new Point2D[]{
            new Point2D.Double(cx - dx * escala / 2, cy - dy * escala / 2),
            new Point2D.Double(cx + dx * escala / 2, cy + dy * escala / 2)};
    }

    private String distanciaDe(RutaDTO ruta) {
        return ruta != null ? String.format(Locale.US, "%.1f km", ruta.getDistanciaKm()) : "No disponible";
    }

    private String tiempoDe(RutaDTO ruta) {
        return ruta != null && ruta.getTiempoEstimado() != null ? ruta.getTiempoEstimado() : "-";
    }
    
    private void drawMapNode(Graphics2D g2, int x, int y, Color color) {
        g2.setColor(color);
        g2.fillOval(x - 7, y - 7, 14, 14);
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(2));
        g2.drawOval(x - 7, y - 7, 14, 14);
    }

    private void drawNodeLabel(Graphics2D g2, String text, int x, int y, int anchoMapa, int altoMapa) {
        Font font = new Font("SansSerif", Font.BOLD, 10);
        g2.setFont(font);
        FontMetrics fm = g2.getFontMetrics();
        int width = fm.stringWidth(text) + 12;
        int height = 18;
        x = Math.max(6, Math.min(x, anchoMapa - width - 6));
        y = Math.max(6, Math.min(y, altoMapa - height - 6));

        g2.setColor(new Color(40, 40, 40, 220));
        g2.fill(new RoundRectangle2D.Float(x, y, width, height, 8, 8));
        g2.setColor(Color.WHITE);
        g2.drawString(text, x + 6, y + 13);
    }

    private JPanel createInfoPanel(String distancia, String tiempo, String tipoCarretera) {
        JPanel panel = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(COLOR_PANEL_INTERNO);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
                g2.dispose();
            }
        };
        panel.setOpaque(false);

        // Distancia Estimada
        JLabel lblDistTitle = new JLabel("Distancia Estimada");
        lblDistTitle.setFont(new Font("SansSerif", Font.PLAIN, 10));
        lblDistTitle.setForeground(Color.GRAY);
        lblDistTitle.setBounds(15, 10, 110, 15);
        panel.add(lblDistTitle);

        JLabel lblDistVal = new JLabel(distancia);
        lblDistVal.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblDistVal.setForeground(Color.WHITE);
        lblDistVal.setBounds(15, 30, 110, 22);
        panel.add(lblDistVal);

        JSeparator sep1 = new JSeparator(SwingConstants.VERTICAL);
        sep1.setBounds(130, 12, 2, 45);
        sep1.setForeground(Color.DARK_GRAY);
        panel.add(sep1);

        // Tiempo Estimado
        JLabel lblTiempoTitle = new JLabel("Tiempo Estimado");
        lblTiempoTitle.setFont(new Font("SansSerif", Font.PLAIN, 10));
        lblTiempoTitle.setForeground(Color.GRAY);
        lblTiempoTitle.setBounds(145, 10, 110, 15);
        panel.add(lblTiempoTitle);

        JLabel lblTiempoVal = new JLabel(tiempo);
        lblTiempoVal.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblTiempoVal.setForeground(Color.WHITE);
        lblTiempoVal.setBounds(145, 30, 110, 22);
        panel.add(lblTiempoVal);

        JSeparator sep2 = new JSeparator(SwingConstants.VERTICAL);
        sep2.setBounds(265, 12, 2, 45);
        sep2.setForeground(Color.DARK_GRAY);
        panel.add(sep2);

        // Tipo de Carretera
        JLabel lblTipoTitle = new JLabel("Tipo de Carretera");
        lblTipoTitle.setFont(new Font("SansSerif", Font.PLAIN, 10));
        lblTipoTitle.setForeground(Color.GRAY);
        lblTipoTitle.setBounds(280, 10, 120, 15);
        panel.add(lblTipoTitle);

        JLabel lblTipoVal = new JLabel(tipoCarretera);
        lblTipoVal.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblTipoVal.setForeground(Color.WHITE);
        lblTipoVal.setBounds(280, 30, 120, 22);
        panel.add(lblTipoVal);

        return panel;
    }
    
    private void extraerCiudades() {
            PuntoTrasladoDTO orig = solicitud.getOrigen();
                ciudadOrigen = orig.getCiudad().trim();
            
            PuntoTrasladoDTO dest = solicitud.getDestino();
                ciudadDestino = dest.getCiudad().trim();
    }

    private void btnRegresarActionPerformed(ActionEvent evt) {
        control.irAEvaluacion();
    }

    private void btnConfirmarActionPerformed(ActionEvent evt) {
        String ruta = chkRutaA.isSelected() ? "A" : (chkRutaB.isSelected() ? "B" : null);
        control.confirmarRuta(ruta);
    }
}
