/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pantallas;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JPanel;
import javax.swing.Scrollable;

/**
 *
 * @author Jaime
 */
public class TarjetaDisponibilidad extends JPanel {
    
    public static final String DISPONIBLE = "DISPONIBLE";
    public static final String NO_DISPONIBLE = "NO DISPONIBLE";

    private static final Color COLOR_CARD_FONDO = new Color(48, 48, 48);
    private static final Color COLOR_NARANJA = new Color(255, 130, 28);
    private static final Color COLOR_BORDE_GRIS = new Color(75, 75, 75);
    private static final Color COLOR_TEXTO_GRIS = new Color(150, 150, 150);
    private static final Color COLOR_VERDE = new Color(80, 200, 60);
    private static final Color COLOR_ROJO = new Color(230, 40, 40);
    private static final Color COLOR_AMARILLO = new Color(225, 215, 40);

    private final String titulo;
    private final String subtitulo;
    private final String disponibilidad;
    private final boolean esVehiculo;
    private boolean seleccionada = false;

    public TarjetaDisponibilidad(String titulo, String subtitulo, String disponibilidad, boolean esVehiculo) {
        this.titulo = titulo;
        this.subtitulo = subtitulo;
        this.disponibilidad = disponibilidad == null ? NO_DISPONIBLE : disponibilidad;
        this.esVehiculo = esVehiculo;
        setOpaque(false);
        setPreferredSize(new Dimension(170, 115));
        setCursor(esSeleccionable() ? new Cursor(Cursor.HAND_CURSOR) : Cursor.getDefaultCursor());
    }

    public static JPanel crearGrid() {
        return new GridTarjetas();
    }

    private static class GridTarjetas extends JPanel implements Scrollable {

        GridTarjetas() {
            super(new GridLayout(0, 3, 12, 12));
            setOpaque(false);
        }

        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(Rectangle visibleRect, int orientation, int direction) {
            return 16;
        }

        @Override
        public int getScrollableBlockIncrement(Rectangle visibleRect, int orientation, int direction) {
            return 120;
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true;
        }

        @Override
        public boolean getScrollableTracksViewportHeight() {
            return false;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth();
        int h = getHeight();

        // fondo y borde
        g2.setColor(COLOR_CARD_FONDO);
        g2.fill(new RoundRectangle2D.Float(0, 0, w, h, 14, 14));
        g2.setColor(seleccionada ? COLOR_NARANJA : COLOR_BORDE_GRIS);
        g2.setStroke(new BasicStroke(seleccionada ? 2.5f : 1.2f));
        g2.draw(new RoundRectangle2D.Float(1, 1, w - 2, h - 2, 14, 14));

        // icono
        g2.setStroke(new BasicStroke(1.6f));
        if (esVehiculo) {
            g2.setColor(COLOR_NARANJA);
            g2.drawRect(14, 26, 14, 12);
            g2.drawRect(28, 18, 22, 20);
            g2.drawOval(17, 36, 6, 6);
            g2.drawOval(32, 36, 6, 6);
            g2.drawOval(42, 36, 6, 6);
        } else {
            g2.setColor(Color.WHITE);
            g2.fill(new Ellipse2D.Float(14, 14, 26, 26));
            g2.setColor(COLOR_CARD_FONDO);
            g2.fill(new Ellipse2D.Float(22, 18, 10, 10));
            g2.fill(new Ellipse2D.Float(18, 29, 18, 14));
        }

        if (esSeleccionable()) {
            int cx = w - 30;
            int cy = 14;
            if (seleccionada) {
                g2.setColor(COLOR_NARANJA);
                g2.fillRect(cx, cy, 16, 16);
                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(2f));
                g2.drawLine(cx + 3, cy + 8, cx + 7, cy + 12);
                g2.drawLine(cx + 7, cy + 12, cx + 13, cy + 4);
            } else {
                g2.setColor(COLOR_TEXTO_GRIS);
                g2.setStroke(new BasicStroke(1.2f));
                g2.drawRect(cx, cy, 16, 16);
            }
        }

        // textos
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 13));
        g2.drawString(titulo, 14, 64);
        g2.setColor(COLOR_TEXTO_GRIS);
        g2.setFont(new Font("SansSerif", Font.PLAIN, 11));
        g2.drawString(subtitulo, 14, 82);
        g2.setColor(colorDisponibilidad());
        g2.setFont(new Font("SansSerif", Font.BOLD, 11));
        g2.drawString(textoDisponibilidad(), 14, 100);
        g2.dispose();
    }  
    
    
    public boolean esSeleccionable() {
        return DISPONIBLE.equals(disponibilidad);
    }

    public boolean isSeleccionada() {
        return seleccionada;
    }

    public void setSeleccionada(boolean seleccionada) {
        this.seleccionada = seleccionada;
        repaint();
    }

    private String textoDisponibilidad() {
        if (DISPONIBLE.equals(disponibilidad)) {
            return "✓ Disponible";
        }
        if (NO_DISPONIBLE.equals(disponibilidad)) {
            return "No Disponible";
        }
        String t = disponibilidad.toLowerCase();
        return Character.toUpperCase(t.charAt(0)) + t.substring(1);
    }

    private Color colorDisponibilidad() {
        if (DISPONIBLE.equals(disponibilidad)) {
            return COLOR_VERDE;
        }
        if (NO_DISPONIBLE.equals(disponibilidad)) {
            return COLOR_ROJO;
        }
        return COLOR_AMARILLO;
    }
}
