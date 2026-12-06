/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pantallas;

import Control.ControlMercanciaTerrestre;
import DTOS.OrdenTransporteDTO;
import DTOS.UnidadDTO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Jaime
 */
public class PantallaAsignarVehiculo extends JFrame {

    private ControlMercanciaTerrestre control;
    private OrdenTransporteDTO orden;
    private List<UnidadDTO> unidades;

    private final List<TarjetaDisponibilidad> tarjetas = new ArrayList<>();
    private UnidadDTO unidadSeleccionada;

    private JButton btnRegresar;
    private JButton btnAsignarOperador;

    private static final Color COLOR_FONDO = new Color(54, 54, 54);
    private static final Color COLOR_PANEL_INTERNO = new Color(42, 42, 42);
    private static final Color COLOR_NARANJA = new Color(255, 130, 28);
    private static final Color COLOR_BADGE = new Color(90, 90, 90);

    public PantallaAsignarVehiculo(ControlMercanciaTerrestre control, OrdenTransporteDTO orden, List<UnidadDTO> unidades) {
        this.control = control;
        this.orden = orden;
        this.unidades = unidades != null ? unidades : new ArrayList<>();
        initComponents();
        this.setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Asignar Vehiculo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 640);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(null);
        panelPrincipal.setBackground(COLOR_FONDO);

        JPanel lineaInferior = new JPanel();
        lineaInferior.setBackground(COLOR_NARANJA);
        lineaInferior.setBounds(20, 535, 795, 2);
        panelPrincipal.add(lineaInferior);

        // encabezado de la orden
        JPanel panelOrden = crearPanelRedondo(COLOR_NARANJA, 18);
        panelOrden.setBounds(25, 20, 790, 40);
        panelOrden.setLayout(new GridBagLayout());
        JLabel lblOrden = new JLabel("Orden - Folio: " + orden.getFolio() + "  |  Cliente: " + valor(orden.getCliente()));
        lblOrden.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblOrden.setForeground(Color.WHITE);
        panelOrden.add(lblOrden);
        panelPrincipal.add(panelOrden);

        // datos con los que se filtra y se calcula la disponibilidad
        String tipo = orden.getTipoUnidad() != null ? orden.getTipoUnidad().getNombre() : "-";
        String salida = orden.getFechaSalida() != null
                ? orden.getFechaSalida().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) : "-";
        JPanel panelInfo = crearPanelRedondo(COLOR_BADGE, 12);
        panelInfo.setBounds(25, 70, 790, 30);
        panelInfo.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 6));
        JLabel lblInfo = new JLabel("Unidad Requerida: " + tipo + "      Fecha de Salida: " + salida);
        lblInfo.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblInfo.setForeground(Color.WHITE);
        panelInfo.add(lblInfo);
        panelPrincipal.add(panelInfo);

        // tarjetas
        JPanel panelUnidades = crearPanelRedondo(COLOR_PANEL_INTERNO, 18);
        panelUnidades.setLayout(new BorderLayout());
        panelUnidades.setBounds(120, 115, 610, 405);
        panelUnidades.setBorder(new EmptyBorder(12, 15, 15, 15));

        JLabel lblTitulo = new JLabel("Vehículos Aprobados y Disponibles", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, COLOR_NARANJA), new EmptyBorder(0, 0, 10, 0)));
        panelUnidades.add(lblTitulo, BorderLayout.NORTH);

        JPanel grid = TarjetaDisponibilidad.crearGrid();
        grid.setBorder(new EmptyBorder(12, 0, 0, 0));
        for (UnidadDTO u : unidades) {
            String subtitulo = u.getTipoUnidad() != null ? u.getTipoUnidad().getNombre() : "";
            TarjetaDisponibilidad t = new TarjetaDisponibilidad(u.getNombre(), subtitulo, u.getDisponibilidad(), true);
            t.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    seleccionar(t, u);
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
        panelUnidades.add(scroll, BorderLayout.CENTER);
        panelPrincipal.add(panelUnidades);

        btnRegresar = crearBoton("Regresar");
        btnRegresar.setBounds(30, 550, 140, 35);
        btnRegresar.addActionListener(this::btnRegresarActionPerformed);
        panelPrincipal.add(btnRegresar);

        btnAsignarOperador = crearBoton("Asignar Operador");
        btnAsignarOperador.setBounds(645, 550, 170, 35);
        btnAsignarOperador.addActionListener(this::btnAsignarOperadorActionPerformed);
        panelPrincipal.add(btnAsignarOperador);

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
    
        // solo una unidad seleccionada a la vez, y solo si está disponible
    private void seleccionar(TarjetaDisponibilidad tarjeta, UnidadDTO unidad) {
        if (!tarjeta.esSeleccionable()) {
            return;
        }
        for (TarjetaDisponibilidad t : tarjetas) {
            t.setSeleccionada(false);
        }
        tarjeta.setSeleccionada(true);
        unidadSeleccionada = unidad;
    }

    private void btnRegresarActionPerformed(ActionEvent evt) {
        control.regresarAOrdenesPendientes();
    }

    private void btnAsignarOperadorActionPerformed(ActionEvent evt) {
        control.irAAsignarOperador(unidadSeleccionada);
    }
}
