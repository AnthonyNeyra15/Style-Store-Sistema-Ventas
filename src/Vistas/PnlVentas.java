/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Vistas;

import Controlador.VentasController;
import Modelo.Cliente;
import Modelo.Producto;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import Modelo.PagoEfectivo;
import Modelo.PagoTarjeta;
import Modelo.PagoYape;

/**
 *
 * @author Anthony Paolo
 */
public class PnlVentas extends javax.swing.JPanel {
    private final VentasController ventasController =
        new VentasController();
    
    private List<Cliente> clientesVenta = new ArrayList<Cliente>();
    private List<Producto> productosVenta = new ArrayList<>();
    
    private void cargarCombos() {
    try {
        clientesVenta = ventasController.listarClientesParaVentas();
        productosVenta = ventasController.listarProductosParaVentas();

        cboCliente.removeAllItems();
        for (Cliente cliente : clientesVenta) {
            cboCliente.addItem(
                cliente.getNombres() + " " + cliente.getApellidos()
            );
        }

        cboProducto.removeAllItems();
        for (Producto producto : productosVenta) {
            cboProducto.addItem(
                producto.getCodigo() + " - " + producto.getNombre()
                + " | Talla: " + producto.getTalla()
                + " | Color: " + producto.getColor()
            );
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(
            this,
            "Error al cargar clientes y productos: " + e.getMessage(),
            "Error de base de datos",
            JOptionPane.ERROR_MESSAGE
        );
    }

}
    public void actualizarCombos() {
        cargarCombos();
    }
    
    private void cargarNumeroVenta() {
        try {
            String numero = ventasController.obtenerSiguienteNumeroVenta();
            txtnVentas.setText(numero);
            txtnVentas.setEditable(false);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo generar el número de venta: "
                    + e.getMessage(),
                    "Error de base de datos",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    
    private void configurarTablaVentas() {
        DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"Producto", "Cantidad", "Precio unitario", "Importe"},
            0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tblVentas.setModel(modelo);
    }
    
    /**
     * Creates new form PnlVentas
     */
    public PnlVentas() {
        initComponents();
        cargarCombos();
        cargarNumeroVenta();
        
        btnEfectivo.addActionListener(e -> {
        ventasController.seleccionarMetodoPago(new PagoEfectivo());
        JOptionPane.showMessageDialog(this, "Método seleccionado: Efectivo");
    });

    btnTarjeta.addActionListener(e -> {
        ventasController.seleccionarMetodoPago(new PagoTarjeta());
        JOptionPane.showMessageDialog(this, "Método seleccionado: Tarjeta");
    });

    btnYape.addActionListener(e -> {
        ventasController.seleccionarMetodoPago(new PagoYape());
        JOptionPane.showMessageDialog(this, "Método seleccionado: Yape");
    });
    
        btnCancelar.addActionListener(e -> cancelarVenta());

        btnLimpiar.addActionListener(e -> txtCantidad.setText(""));
    }

    
    private void cancelarVenta() {

        if (ventasController.getVentaActual() == null) {
            JOptionPane.showMessageDialog(
                this,
                "No hay una venta en preparación.",
                "Aviso",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(
            this,
            "¿Está seguro de cancelar la venta en preparación?",
            "Cancelar venta",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        if (respuesta == JOptionPane.YES_OPTION) {

            ventasController.cancelarVenta();

            DefaultTableModel modelo =
                (DefaultTableModel) tblVentas.getModel();

            modelo.setRowCount(0);

            jlblSubtotal.setText("S/ 0.00");
            jlblDescuento.setText("S/ 0.00");
            jlblTotal.setText("S/ 0.00");

            txtCantidad.setText("");

            cboCliente.setEnabled(true);

            cargarNumeroVenta();

            JOptionPane.showMessageDialog(
                this,
                "La venta en preparación fue cancelada."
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

        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtnVentas = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        btnAgregar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblVentas = new javax.swing.JTable();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel11 = new javax.swing.JLabel();
        btnEfectivo = new javax.swing.JButton();
        btnTarjeta = new javax.swing.JButton();
        btnYape = new javax.swing.JButton();
        btnConfirmar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        cboCliente = new javax.swing.JComboBox<>();
        cboProducto = new javax.swing.JComboBox<>();
        btnLimpiar = new javax.swing.JButton();
        btnEliminarDetalle = new javax.swing.JButton();
        jlblTotal = new javax.swing.JLabel();
        jlblSubtotal = new javax.swing.JLabel();
        jlblDescuento = new javax.swing.JLabel();

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel1.setText("Registro de Ventas");
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 10, -1, -1));

        jLabel2.setText("N° de Venta");
        add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 50, -1, -1));

        txtnVentas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtnVentasActionPerformed(evt);
            }
        });
        add(txtnVentas, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 50, 200, -1));

        jLabel4.setText("Cliente");
        add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 80, -1, -1));

        jLabel5.setText("Agregar Producto");
        add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 50, -1, -1));

        jLabel6.setText("Cantidad");
        add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 80, -1, -1));
        add(txtCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 80, 290, -1));

        btnAgregar.setBackground(new java.awt.Color(0, 153, 255));
        btnAgregar.setText("AGREGAR");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });
        add(btnAgregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 120, 110, -1));

        tblVentas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "PRODUCTO", "CANTIDAD", "PRECIO UNITARIO", "IMPORTE"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Integer.class, java.lang.Double.class, java.lang.Double.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblVentas);

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 720, 130));

        jLabel8.setText("Subtotal:");
        add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 290, -1, -1));

        jLabel9.setText("Descuento:");
        add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 310, -1, -1));

        jLabel10.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        jLabel10.setText("Total:");
        add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 330, -1, -1));
        add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 350, 710, 10));

        jLabel11.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        jLabel11.setText("Medio de Pago");
        add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 360, -1, -1));

        btnEfectivo.setBackground(new java.awt.Color(153, 255, 0));
        btnEfectivo.setText("Efectivo");
        add(btnEfectivo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 390, -1, -1));

        btnTarjeta.setBackground(new java.awt.Color(0, 255, 255));
        btnTarjeta.setText("Tarjeta");
        add(btnTarjeta, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 390, -1, -1));

        btnYape.setBackground(new java.awt.Color(255, 51, 255));
        btnYape.setText("Yape");
        add(btnYape, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 390, -1, -1));

        btnConfirmar.setBackground(new java.awt.Color(0, 204, 0));
        btnConfirmar.setText("Confirmar Venta");
        btnConfirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarActionPerformed(evt);
            }
        });
        add(btnConfirmar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 440, 330, 46));

        btnCancelar.setText("Cancelar Venta");
        add(btnCancelar, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 440, 340, 46));

        cboCliente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "." }));
        add(cboCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 80, 230, -1));

        cboProducto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "." }));
        add(cboProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 50, 290, -1));

        btnLimpiar.setText("LIMPIAR");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        add(btnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 120, 110, -1));

        btnEliminarDetalle.setBackground(new java.awt.Color(255, 0, 51));
        btnEliminarDetalle.setText("Eliminar Detalle");
        btnEliminarDetalle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarDetalleActionPerformed(evt);
            }
        });
        add(btnEliminarDetalle, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 290, 130, -1));
        add(jlblTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 330, 60, -1));
        add(jlblSubtotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 290, 60, -1));
        add(jlblDescuento, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 310, 60, -1));
    }// </editor-fold>//GEN-END:initComponents

    private void txtnVentasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnVentasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnVentasActionPerformed

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
       try {

        String resultado = ventasController.registrarVenta();

        JOptionPane.showMessageDialog(
            this,
            resultado + "\n\n"
            + "Número de venta: " + txtnVentas.getText()
            + "\nVenta registrada correctamente.",
            "Venta exitosa",
            JOptionPane.INFORMATION_MESSAGE
        );

        // Limpiar la tabla
        DefaultTableModel modelo =
            (DefaultTableModel) tblVentas.getModel();

        modelo.setRowCount(0);

        // Reiniciar importes
        jlblSubtotal.setText("S/ 0.00");
        jlblDescuento.setText("S/ 0.00");
        jlblTotal.setText("S/ 0.00");

        // Habilitar nuevamente la selección del cliente
        cboCliente.setEnabled(true);

        // Actualizar productos, clientes y número de venta
        cargarCombos();
        cargarNumeroVenta();

        txtCantidad.setText("");

    } catch (SQLException | IllegalArgumentException
             | IllegalStateException e) {

        JOptionPane.showMessageDialog(
            this,
            e.getMessage(),
            "No se pudo registrar la venta",
            JOptionPane.ERROR_MESSAGE
        );
    }  // TODO add your handling code here:
    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
      int indiceProducto = cboProducto.getSelectedIndex();
        int indiceCliente = cboCliente.getSelectedIndex();

        if (indiceProducto == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un producto.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (indiceCliente == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un cliente.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String numeroVenta = txtnVentas.getText().trim();

        if (numeroVenta.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese el número de venta.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String textoCantidad = txtCantidad.getText().trim();
        int cantidad;

        try {
            cantidad = Integer.parseInt(textoCantidad);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese una cantidad entera válida.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            if (ventasController.getVentaActual() == null) {
                Cliente cliente = clientesVenta.get(indiceCliente);
                ventasController.iniciarVenta(numeroVenta, cliente);
            }

            Producto producto = productosVenta.get(indiceProducto);

            ventasController.agregarDetalle(producto, cantidad);
            cboCliente.setEnabled(false);

            DefaultTableModel modelo =
                    (DefaultTableModel) tblVentas.getModel();

            modelo.addRow(new Object[]{
                producto.getNombre()
                        + " - Talla: " + producto.getTalla()
                        + " - Color: " + producto.getColor(),
                cantidad,
                producto.getPrecio(),
                cantidad * producto.getPrecio()
            });

            jlblSubtotal.setText(String.format(
                    "S/ %.2f",
                    ventasController.obtenerSubtotal()
            ));

            jlblDescuento.setText(String.format(
                    "S/ %.2f",
                    ventasController.obtenerDescuento()
            ));

            jlblTotal.setText(String.format(
                    "S/ %.2f",
                    ventasController.obtenerTotal()
            ));

            txtCantidad.setText("");

        } catch (IllegalArgumentException | IllegalStateException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnEliminarDetalleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarDetalleActionPerformed
         int filaSeleccionada = tblVentas.getSelectedRow();

        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione el detalle que desea eliminar.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            ventasController.eliminarDetalle(filaSeleccionada);

            DefaultTableModel modelo =
                    (DefaultTableModel) tblVentas.getModel();

            modelo.removeRow(filaSeleccionada);

            jlblSubtotal.setText(String.format(
                    "S/ %.2f",
                    ventasController.obtenerSubtotal()
            ));

            jlblDescuento.setText(String.format(
                    "S/ %.2f",
                    ventasController.obtenerDescuento()
            ));

            jlblTotal.setText(String.format(
                    "S/ %.2f",
                    ventasController.obtenerTotal()
            ));

        } catch (IllegalArgumentException | IllegalStateException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }//GEN-LAST:event_btnEliminarDetalleActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnLimpiarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JButton btnEfectivo;
    private javax.swing.JButton btnEliminarDetalle;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnTarjeta;
    private javax.swing.JButton btnYape;
    private javax.swing.JComboBox<String> cboCliente;
    private javax.swing.JComboBox<String> cboProducto;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel jlblDescuento;
    private javax.swing.JLabel jlblSubtotal;
    private javax.swing.JLabel jlblTotal;
    private javax.swing.JTable tblVentas;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtnVentas;
    // End of variables declaration//GEN-END:variables
}
