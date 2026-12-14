/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Vistas;

import Controlador.HistorialVentasController;
import Modelo.VentaHistorial;
import Modelo.DetalleVentaHistorial;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.ArrayList;
import java.util.function.Consumer;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.AbstractCellEditor;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableCellEditor;

/**
 *
 * @author Anthony Paolo
 */
public class PnlHistorialVentas extends javax.swing.JPanel {
    
    private final HistorialVentasController historialController =
        new HistorialVentasController();

    private final DateTimeFormatter formatoFecha =
        DateTimeFormatter.ofPattern("dd/MM/yyyy");
    
    private List<VentaHistorial> ventasMostradas = new ArrayList<>();

    /**
     * Creates new form PnlHistorialVentas
     */
    public PnlHistorialVentas() {
        initComponents();
        btnFiltrar.addActionListener(e -> filtrarHistorial());

        cargarHistorial();
        configurarBotonDetalles();
    }
    
   
private void configurarBotonDetalles() {

    int columnaDetalles = 4;

    tblHistorial.getColumnModel()
            .getColumn(columnaDetalles)
            .setCellRenderer(new BotonRenderer());
    
    

    tblHistorial.getColumnModel()
            .getColumn(columnaDetalles)
            .setCellEditor(new BotonEditor(tblHistorial, fila -> {

                VentaHistorial venta = ventasMostradas.get(fila);

                try {

                    List<DetalleVentaHistorial> detalles =
                            historialController.obtenerDetalles(
                                    venta.getIdVenta()
                            );

                    FrmDetalleVenta ventana = new FrmDetalleVenta(
                            (java.awt.Frame) javax.swing.SwingUtilities
                                    .getWindowAncestor(this),
                            true,
                            venta,
                            detalles
                    );

                    ventana.setLocationRelativeTo(null);
                    ventana.setVisible(true);

                } catch (SQLException e) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Error al consultar los detalles: "
                            + e.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }));

    tblHistorial.setRowHeight(30);
    
    tblHistorial.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
    @Override
    public void mouseMoved(java.awt.event.MouseEvent e) {
        int fila = tblHistorial.rowAtPoint(e.getPoint());
        int columna = tblHistorial.columnAtPoint(e.getPoint());

        if (fila >= 0 && columna == 4) {
            tblHistorial.setCursor(
                    new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
            );
        } else {
            tblHistorial.setCursor(
                    new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR)
            );
        }
    }
});
}

    
    private class BotonRenderer extends JButton
        implements TableCellRenderer {

    public BotonRenderer() {
        setText("Ver detalles");
        setFocusPainted(false);
        setBackground(new java.awt.Color(51, 153, 255));
        setForeground(java.awt.Color.WHITE);
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table,
            Object value,
            boolean isSelected,
            boolean hasFocus,
            int row,
            int column) {

        return this;
    }
}
    
    private class BotonEditor extends AbstractCellEditor
        implements TableCellEditor, ActionListener {

    private final JButton boton;
    private final JTable tabla;
    private final Consumer<Integer> accion;
    private int fila;

    public BotonEditor(JTable tabla, Consumer<Integer> accion) {

        this.tabla = tabla;
        this.accion = accion;

        boton = new JButton("Ver detalles");
        boton.setFocusPainted(false);
        boton.setBackground(new java.awt.Color(51, 153, 255));
        boton.setForeground(java.awt.Color.WHITE);

        boton.addActionListener(this);
    }

    @Override
    public Component getTableCellEditorComponent(
            JTable table,
            Object value,
            boolean isSelected,
            int row,
            int column) {

        fila = row;
        return boton;
    }

    @Override
    public Object getCellEditorValue() {
        return "Ver detalles";
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        int filaModelo = tabla.convertRowIndexToModel(fila);

        fireEditingStopped();

        accion.accept(filaModelo);
    }
}
    
    private void cargarHistorial() {
    try {
        List<VentaHistorial> ventas = historialController.buscarVentas(
                null, null, null, null, null
        );

        cargarCombos(ventas);
        mostrarVentas(ventas);

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(
                this,
                "Error al cargar el historial de ventas: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
    
    private void cargarCombos(List<VentaHistorial> ventas) {

    cboNVenta.removeAllItems();
    cboCliente.removeAllItems();

    cboNVenta.addItem("Todas");
    cboCliente.addItem("Todas");

    Set<String> numerosVenta = new LinkedHashSet<>();
    Set<String> clientes = new LinkedHashSet<>();

    for (VentaHistorial venta : ventas) {
        numerosVenta.add(venta.getNumeroVenta());
        clientes.add(venta.getCliente());
    }

    for (String numero : numerosVenta) {
        cboNVenta.addItem(numero);
    }

    for (String cliente : clientes) {
        cboCliente.addItem(cliente);
    }
}
    
    private void mostrarVentas(List<VentaHistorial> ventas) {

        ventasMostradas = new ArrayList<>(ventas);

        DefaultTableModel modelo =
            (DefaultTableModel) tblHistorial.getModel();

        modelo.setRowCount(0);

        for (VentaHistorial venta : ventas) {

            modelo.addRow(new Object[]{
                venta.getNumeroVenta(),
                venta.getFecha().format(
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
                ),
                venta.getCliente(),
                venta.getMedioPago(),
                "Ver detalles"
            });
        }
    }
    
    private void filtrarHistorial() {

    try {
        String numeroVenta = cboNVenta.getSelectedItem() == null
                || cboNVenta.getSelectedItem().equals("Todas")
                ? null
                : cboNVenta.getSelectedItem().toString();

        String cliente = cboCliente.getSelectedItem() == null
                || cboCliente.getSelectedItem().equals("Todas")
                ? null
                : cboCliente.getSelectedItem().toString();

        String dni = txtDNI.getText().trim();

        LocalDate fechaDesde = null;
        LocalDate fechaHasta = null;

        if (!txtdesde.getText().trim().isEmpty()) {
            fechaDesde = LocalDate.parse(
                    txtdesde.getText().trim(), formatoFecha
            );
        }

        if (!txtHasta.getText().trim().isEmpty()) {
            fechaHasta = LocalDate.parse(
                    txtHasta.getText().trim(), formatoFecha
            );
        }

        if (fechaDesde != null && fechaHasta != null
                && fechaDesde.isAfter(fechaHasta)) {

            JOptionPane.showMessageDialog(
                    this,
                    "La fecha desde no puede ser posterior a la fecha hasta.",
                    "Validación",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        List<VentaHistorial> ventas = historialController.buscarVentas(
                numeroVenta,
                cliente,
                dni.isEmpty() ? null : dni,
                fechaDesde,
                fechaHasta
        );

        mostrarVentas(ventas);

    } catch (DateTimeParseException e) {

        JOptionPane.showMessageDialog(
                this,
                "Ingrese las fechas con el formato dd/MM/yyyy.",
                "Formato de fecha incorrecto",
                JOptionPane.WARNING_MESSAGE
        );

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
                this,
                "Error al filtrar el historial: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        cboNVenta = new javax.swing.JComboBox<>();
        cboCliente = new javax.swing.JComboBox<>();
        txtDNI = new javax.swing.JTextField();
        txtdesde = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtHasta = new javax.swing.JTextField();
        btnFiltrar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblHistorial = new javax.swing.JTable();

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("FILTROS");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("HISTORIAL DE VENTAS");

        jLabel3.setText("N° Venta");

        jLabel4.setText("DNI");

        jLabel5.setText("Cliente");

        jLabel6.setText("Fecha Desde");

        cboNVenta.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "." }));
        cboNVenta.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        cboCliente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "." }));
        cboCliente.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        jLabel7.setText("Hasta");

        txtHasta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHastaActionPerformed(evt);
            }
        });

        btnFiltrar.setBackground(new java.awt.Color(51, 153, 255));
        btnFiltrar.setText("FILTRAR");
        btnFiltrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        tblHistorial.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N° Venta", "Fecha", "Cliente", "Medio de Pago", "Detalles"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblHistorial);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 699, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel3))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(cboNVenta, 0, 172, Short.MAX_VALUE)
                                    .addComponent(txtDNI)
                                    .addComponent(txtdesde))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(66, 66, 66)
                                        .addComponent(jLabel5)
                                        .addGap(18, 18, 18))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel7)
                                        .addGap(45, 45, 45)))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(txtHasta)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnFiltrar, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(cboCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 0, Short.MAX_VALUE)))))
                        .addContainerGap(48, Short.MAX_VALUE))))
            .addGroup(layout.createSequentialGroup()
                .addGap(305, 305, 305)
                .addComponent(jLabel2)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel5)
                    .addComponent(cboNVenta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtDNI, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtdesde, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(txtHasta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFiltrar))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 341, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(53, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtHastaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHastaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHastaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JComboBox<String> cboCliente;
    private javax.swing.JComboBox<String> cboNVenta;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblHistorial;
    private javax.swing.JTextField txtDNI;
    private javax.swing.JTextField txtHasta;
    private javax.swing.JTextField txtdesde;
    // End of variables declaration//GEN-END:variables
}
