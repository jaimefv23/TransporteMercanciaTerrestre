/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pantallas;

import Control.ControlMercanciaTerrestre;
import DTOS.OrdenTransporteDTO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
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
public class PantallaOrdenesPendientes extends JFrame {

    private ControlMercanciaTerrestre control;
    private List<OrdenTransporteDTO> ordenes;

    private JTable tblOrdenes;
    private DefaultTableModel modeloTabla;
    private JButton btnRegresar;

    private static final Color COLOR_FONDO = new Color(54, 54, 54);
    private static final Color COLOR_PANEL_INTERNO = new Color(42, 42, 42);
    private static final Color COLOR_FILA_TABLA = new Color(28, 28, 28);
    private static final Color COLOR_NARANJA = new Color(255, 130, 28);

    private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public PantallaOrdenesPendientes(ControlMercanciaTerrestre control, List<OrdenTransporteDTO> ordenes) {
        this.control = control;
        this.ordenes = ordenes != null ? ordenes : new ArrayList<>();
        initComponents();
        mostrarOrdenes();
        this.setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Ordenes Pendientes");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 560);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(null);
        panelPrincipal.setBackground(COLOR_FONDO);

        JPanel lineaSuperior = new JPanel();
        lineaSuperior.setBackground(COLOR_NARANJA);
        lineaSuperior.setBounds(20, 50, 795, 2);
        panelPrincipal.add(lineaSuperior);

        JPanel lineaInferior = new JPanel();
        lineaInferior.setBackground(COLOR_NARANJA);
        lineaInferior.setBounds(20, 460, 795, 2);
        panelPrincipal.add(lineaInferior);

        JLabel lblTitulo = new JLabel("Transporte de Mercancía Terrestre");
        lblTitulo.setFont(new Font("Monospaced", Font.BOLD | Font.ITALIC, 18));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBounds(30, 12, 500, 30);
        panelPrincipal.add(lblTitulo);

        // badge "Órdenes Pendientes"
        JPanel panelBadge = crearPanelRedondo(COLOR_NARANJA, 16);
        panelBadge.setBounds(40, 70, 200, 34);
        panelBadge.setLayout(new GridBagLayout());
        JLabel lblBadge = new JLabel("Órdenes Pendientes");
        lblBadge.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblBadge.setForeground(Color.WHITE);
        panelBadge.add(lblBadge);
        panelPrincipal.add(panelBadge);

        // tabla
        JPanel panelTabla = crearPanelRedondo(COLOR_PANEL_INTERNO, 18);
        panelTabla.setLayout(new BorderLayout());
        panelTabla.setBounds(40, 120, 755, 320);
        panelTabla.setBorder(new EmptyBorder(15, 15, 15, 15));

        String[] columnas = {"Folio", "Fecha Registro", "Fecha Salida", "Origen - Destino", "Estado", "Mercancía"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblOrdenes = new JTable(modeloTabla);
        tblOrdenes.setBackground(COLOR_PANEL_INTERNO);
        tblOrdenes.setForeground(Color.WHITE);
        tblOrdenes.setRowHeight(38);
        tblOrdenes.setShowGrid(false);
        tblOrdenes.setIntercellSpacing(new Dimension(0, 6));
        tblOrdenes.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tblOrdenes.getTableHeader().setBackground(COLOR_PANEL_INTERNO);
        tblOrdenes.getTableHeader().setForeground(Color.WHITE);
        tblOrdenes.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        tblOrdenes.setCursor(new Cursor(Cursor.HAND_CURSOR));
        tblOrdenes.getColumnModel().getColumn(0).setPreferredWidth(90);   // Folio
        tblOrdenes.getColumnModel().getColumn(1).setPreferredWidth(100);  // Fecha Registro
        tblOrdenes.getColumnModel().getColumn(2).setPreferredWidth(100);  // Fecha Salida
        tblOrdenes.getColumnModel().getColumn(3).setPreferredWidth(260);  // Origen - Destino
        tblOrdenes.getColumnModel().getColumn(4).setPreferredWidth(100);  // Estado
        tblOrdenes.getColumnModel().getColumn(5).setPreferredWidth(170);  // Mercancía
        tblOrdenes.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                lbl.setHorizontalAlignment(SwingConstants.CENTER);
                lbl.setOpaque(true);
                lbl.setBackground(isSelected ? COLOR_NARANJA : COLOR_FILA_TABLA);
                lbl.setForeground(Color.WHITE);
                return lbl;
            }
        });
        tblOrdenes.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = tblOrdenes.rowAtPoint(e.getPoint());
                if (fila >= 0 && fila < ordenes.size()) {
                    control.seleccionarOrdenPendiente(ordenes.get(fila));
                }
            }
        });

        JScrollPane scroll = new JScrollPane(tblOrdenes);
        scroll.getViewport().setBackground(COLOR_PANEL_INTERNO);
        scroll.setBorder(null);
        panelTabla.add(scroll, BorderLayout.CENTER);
        panelPrincipal.add(panelTabla);

        btnRegresar = crearBoton("Regresar");
        btnRegresar.setBounds(40, 475, 140, 35);
        btnRegresar.addActionListener(this::btnRegresarActionPerformed);
        panelPrincipal.add(btnRegresar);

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
    

    private void mostrarOrdenes() {
        modeloTabla.setRowCount(0);
        for (OrdenTransporteDTO o : ordenes) {
            String fecha = o.getFechaEmision() != null ? o.getFechaEmision().format(formato) : "-";
            String fechaSalida = o.getFechaSalida() != null ? o.getFechaSalida().format(formato) : "-";
            String origenDestino = valor(o.getOrigen()) + " a " + valor(o.getDestino());
            modeloTabla.addRow(new Object[]{o.getFolio(), fecha, fechaSalida, origenDestino, o.getEstado(), valor(o.getMercancia())});
        }
    }

    private void btnRegresarActionPerformed(ActionEvent evt) {
        control.irAMenuClientes();
    }
}
