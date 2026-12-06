/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pantallas;

import Control.ControlMercanciaTerrestre;
import DTOS.AsignacionOrdenDTO;
import DTOS.OperadorDTO;
import DTOS.OrdenTransporteDTO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jaime
 */
public class PantallaAsignarOperador extends JFrame {

    private ControlMercanciaTerrestre control;
    private AsignacionOrdenDTO asignacion;
    private List<OperadorDTO> operadores;

    private final List<TarjetaDisponibilidad> tarjetas = new ArrayList<>();
    private OperadorDTO operadorSeleccionado;

    private JButton btnRegresar;
    private JButton btnFinalizar;

    private static final Color COLOR_FONDO = new Color(54, 54, 54);
    private static final Color COLOR_PANEL_INTERNO = new Color(42, 42, 42);
    private static final Color COLOR_NARANJA = new Color(255, 130, 28);
    private static final Color COLOR_BADGE = new Color(90, 90, 90);

    public PantallaAsignarOperador(ControlMercanciaTerrestre control, AsignacionOrdenDTO asignacion, List<OperadorDTO> operadores) {
        this.control = control;
        this.asignacion = asignacion;
        this.operadores = operadores != null ? operadores : new ArrayList<>();
        initComponents();
        this.setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Asignar Operador");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 640);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(null);
        panelPrincipal.setBackground(COLOR_FONDO);

        JPanel lineaInferior = new JPanel();
        lineaInferior.setBackground(COLOR_NARANJA);
        lineaInferior.setBounds(20, 535, 795, 2);
        panelPrincipal.add(lineaInferior);

        OrdenTransporteDTO orden = asignacion.getOrden();

        JPanel panelOrden = crearPanelRedondo(COLOR_NARANJA, 18);
        panelOrden.setBounds(25, 20, 790, 40);
        panelOrden.setLayout(new GridBagLayout());
        JLabel lblOrden = new JLabel("Orden - Folio: " + orden.getFolio() + "  |  Cliente: " + valor(orden.getCliente()));
        lblOrden.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblOrden.setForeground(Color.WHITE);
        panelOrden.add(lblOrden);
        panelPrincipal.add(panelOrden);

        String unidad = asignacion.getUnidad() != null ? asignacion.getUnidad().getNombre() : "-";
        JPanel panelInfo = crearPanelRedondo(COLOR_BADGE, 12);
        panelInfo.setBounds(25, 70, 790, 30);
        panelInfo.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 6));
        JLabel lblInfo = new JLabel("Unidad Seleccionada: " + unidad);
        lblInfo.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblInfo.setForeground(Color.WHITE);
        panelInfo.add(lblInfo);
        panelPrincipal.add(panelInfo);

        JPanel panelOperadores = crearPanelRedondo(COLOR_PANEL_INTERNO, 18);
        panelOperadores.setLayout(new BorderLayout());
        panelOperadores.setBounds(70, 115, 710, 405);
        panelOperadores.setBorder(new EmptyBorder(12, 15, 15, 15));

        JLabel lblTitulo = new JLabel("Operadores Aprobados y Disponibles", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, COLOR_NARANJA), new EmptyBorder(0, 0, 10, 0)));
        panelOperadores.add(lblTitulo, BorderLayout.NORTH);

        JPanel grid = TarjetaDisponibilidad.crearGrid();
        grid.setBorder(new EmptyBorder(12, 0, 0, 0));
        for (OperadorDTO o : operadores) {
            String subtitulo = valor(o.getAntiguedad()) + " Antigüedad - " + o.getNumeroViajes() + " Viajes";
            TarjetaDisponibilidad t = new TarjetaDisponibilidad(o.getNombre(), subtitulo, o.getDisponibilidad(), false);
            t.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    seleccionar(t, o);
                }
            });
            tarjetas.add(t);
            grid.add(t);
        }
        JScrollPane scroll = new JScrollPane(grid);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        panelOperadores.add(scroll, BorderLayout.CENTER);
        panelPrincipal.add(panelOperadores);

        btnRegresar = crearBoton("Regresar");
        btnRegresar.setBounds(30, 550, 140, 35);
        btnRegresar.addActionListener(this::btnRegresarActionPerformed);
        panelPrincipal.add(btnRegresar);

        btnFinalizar = crearBoton("Finalizar Proceso");
        btnFinalizar.setBounds(645, 550, 170, 35);
        btnFinalizar.addActionListener(this::btnFinalizarActionPerformed);
        panelPrincipal.add(btnFinalizar);

        setContentPane(panelPrincipal);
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
    
    private void seleccionar(TarjetaDisponibilidad tarjeta, OperadorDTO operador) {
        if (!tarjeta.esSeleccionable()) {
            return;
        }
        for (TarjetaDisponibilidad t : tarjetas) {
            t.setSeleccionada(false);
        }
        tarjeta.setSeleccionada(true);
        operadorSeleccionado = operador;
    }

    private void btnRegresarActionPerformed(ActionEvent evt) {
        control.regresarAAsignarVehiculo();
    }

    private void btnFinalizarActionPerformed(ActionEvent evt) {
        control.finalizarAsignacion(operadorSeleccionado);
    }
}
