/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI_Interfaz;

import Clases.PaqueteTuristico;
import Clases.Promocion;
import Gestiones.GestionPaquete;
import Gestiones.GestionPromocion;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author criscel
 */
public class frmPromocion extends javax.swing.JFrame {
    private PaqueteTuristico[] paquetesCombo;
    private DefaultTableModel modeloPromociones;
    
    /**
     * Creates new form frmPromocion
     */
    public frmPromocion() {
        initComponents();
        initTabla();
        cargarComboPaquetes();
        cargarPromociones();
        initCalculoPrecio();
    }
    
    private void initTabla() {
        modeloPromociones = new DefaultTableModel(
        new Object[]{"Código", "Paquete", "Tipo", "Valor", "Vigencia", "Estado"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false; // ninguna celda editable
        }
    };
    jTable1.setModel(modeloPromociones);
    jTable1.setRowSelectionAllowed(true);
    jTable1.setColumnSelectionAllowed(false);
    jTable1.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

    jTable1.getSelectionModel().addListSelectionListener(evt -> {
        if (!evt.getValueIsAdjusting() && jTable1.getSelectedRow() != -1) {
            int fila = jTable1.getSelectedRow();
            String codigo = modeloPromociones.getValueAt(fila, 0).toString();
            cargarPromocionEnFormulario(codigo);
        }
    });
    }
    
    private void initCalculoPrecio() {
    cboPaquete.addActionListener(evt -> actualizarPrecioFinal());
    cboTipoDescuento.addActionListener(evt -> actualizarPrecioFinal());

    txtValorDescuento.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
        @Override
        public void insertUpdate(javax.swing.event.DocumentEvent e) { actualizarPrecioFinal(); }
        @Override
        public void removeUpdate(javax.swing.event.DocumentEvent e) { actualizarPrecioFinal(); }
        @Override
        public void changedUpdate(javax.swing.event.DocumentEvent e) { actualizarPrecioFinal(); }
    });
}

private void actualizarPrecioFinal() {
    try {
        if (cboPaquete.getSelectedIndex() == -1 || paquetesCombo.length == 0) {
            lblPrecioFinal.setText("Precio Final Estimado:");
            return;
        }

        PaqueteTuristico paquete = paquetesCombo[cboPaquete.getSelectedIndex()];
        String tipoDescuento = cboTipoDescuento.getSelectedItem().toString();
        double valor = Double.parseDouble(txtValorDescuento.getText().trim());

        // Creamos una promoción temporal solo para calcular, sin registrarla
        Promocion promoTemp = new Promocion(
            "TEMP", paquete, tipoDescuento, valor, "", "", "", "Vigente"
        );

        double precioFinal = promoTemp.calcularPrecioFinal();
        lblPrecioFinal.setText("S/ " + String.format("%.2f", precioFinal));

    } catch (NumberFormatException e) {
        lblPrecioFinal.setText("...");
    }
}
    
    
    private void cargarPromocionEnFormulario(String codigo) {
    Promocion p = GestionPromocion.instancia.buscarPorCodigo(codigo);
    if (p == null) return;

    txtCodigo.setText(p.getCodigo());
    txtValorDescuento.setText(String.valueOf(p.getValorDescuento()));
    txtFechaInicio.setText(p.getFechaInicio());
    txtFechaFin.setText(p.getFechaFin());
    txtDescripcion.setText(p.getDescripcion());
    cboTipoDescuento.setSelectedItem(p.getTipoDescuento());
    cboEstado.setSelectedItem(p.getEstado());

    for (int i = 0; i < paquetesCombo.length; i++) {
        if (paquetesCombo[i].getCodigo().equalsIgnoreCase(p.getPaqueteAsociado().getCodigo())) {
            cboPaquete.setSelectedIndex(i);
            break;
        }
    }

    actualizarPrecioFinal(); 
}
    
    private void cargarComboPaquetes() {
        cboPaquete.removeAllItems();
        PaqueteTuristico[] lista = GestionPaquete.instancia.getPaquetes();
        int cont = GestionPaquete.instancia.getCont();
        paquetesCombo = new PaqueteTuristico[cont];
        for (int i = 0; i < cont; i++) {
            paquetesCombo[i] = lista[i];
            cboPaquete.addItem(lista[i].getCodigo() + " - " + lista[i].getNombre());
        }
    }
    
    private void cargarPromociones() {
        modeloPromociones.setRowCount(0);
        Promocion[] lista = GestionPromocion.instancia.getPromociones();
        int cont = GestionPromocion.instancia.getCont();
        for (int i = 0; i < cont; i++) {
            Promocion p = lista[i];
            modeloPromociones.addRow(new Object[]{
                p.getCodigo(),
                p.getPaqueteAsociado().getNombre(),
                p.getTipoDescuento(),
                p.getValorDescuento(),
                p.getFechaInicio() + " - " + p.getFechaFin(),
                p.getEstado()
            });
        }
    }
    
    private void limpiarFormulario() {
        txtCodigo.setText("");
        txtValorDescuento.setText("");
        txtFechaInicio.setText("");
        txtFechaFin.setText("");
        txtDescripcion.setText("");
        if (cboPaquete.getItemCount() > 0) cboPaquete.setSelectedIndex(0);
        cboTipoDescuento.setSelectedIndex(0);
        cboEstado.setSelectedIndex(0);
    }
    
    
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblCodigo = new javax.swing.JLabel();
        lblPaqueteAsociado = new javax.swing.JLabel();
        lblTipoDescuento = new javax.swing.JLabel();
        lblValorDescuento = new javax.swing.JLabel();
        lblFechaInicio = new javax.swing.JLabel();
        lblFechaFin = new javax.swing.JLabel();
        lblDescripcion = new javax.swing.JLabel();
        lblEstado = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        cboPaquete = new javax.swing.JComboBox<>();
        cboTipoDescuento = new javax.swing.JComboBox<>();
        txtValorDescuento = new javax.swing.JTextField();
        txtFechaInicio = new javax.swing.JTextField();
        txtFechaFin = new javax.swing.JTextField();
        txtDescripcion = new javax.swing.JTextField();
        cboEstado = new javax.swing.JComboBox<>();
        btnRegistrarPromocion = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        lblPrecioFinal = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblCodigo.setText("Código");

        lblPaqueteAsociado.setText("Paquete Asociado");

        lblTipoDescuento.setText("Tipo de Descuento");

        lblValorDescuento.setText("Valor Descuento");

        lblFechaInicio.setText("Fecha Inicio");

        lblFechaFin.setText("Fecha Fin");

        lblDescripcion.setText("Descripción");

        lblEstado.setText("Estado");

        cboTipoDescuento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Porcentaje", "Monto Fjo", "Temporada" }));

        cboEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Vigente", "Vencida", "Cancelada" }));

        btnRegistrarPromocion.setText("Registrar");
        btnRegistrarPromocion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarPromocionActionPerformed(evt);
            }
        });

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jLabel1.setText("Precio Final Estimado:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 466, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblEstado)
                            .addComponent(lblDescripcion)
                            .addComponent(lblFechaFin)
                            .addComponent(lblFechaInicio)
                            .addComponent(lblValorDescuento)
                            .addComponent(lblTipoDescuento)
                            .addComponent(lblPaqueteAsociado)
                            .addComponent(lblCodigo))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtCodigo)
                                .addComponent(cboPaquete, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cboTipoDescuento, 0, 350, Short.MAX_VALUE)
                                .addComponent(txtValorDescuento))
                            .addComponent(txtDescripcion)
                            .addComponent(cboEstado, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtFechaInicio)
                            .addComponent(txtFechaFin)))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addComponent(btnRegistrarPromocion)
                        .addGap(18, 18, 18)
                        .addComponent(btnActualizar)
                        .addGap(26, 26, 26)
                        .addComponent(btnEliminar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnBuscar)
                        .addGap(18, 18, 18)
                        .addComponent(btnLimpiar)))
                .addGap(57, 57, 57))
            .addGroup(layout.createSequentialGroup()
                .addGap(142, 142, 142)
                .addComponent(jLabel1)
                .addGap(54, 54, 54)
                .addComponent(lblPrecioFinal, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCodigo)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPaqueteAsociado)
                    .addComponent(cboPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTipoDescuento)
                    .addComponent(cboTipoDescuento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblValorDescuento)
                    .addComponent(txtValorDescuento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFechaInicio)
                    .addComponent(txtFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFechaFin)
                    .addComponent(txtFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDescripcion)
                    .addComponent(txtDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEstado)
                    .addComponent(cboEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrarPromocion)
                    .addComponent(btnActualizar)
                    .addComponent(btnEliminar)
                    .addComponent(btnLimpiar)
                    .addComponent(btnBuscar))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 133, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel1)
                    .addComponent(lblPrecioFinal, javax.swing.GroupLayout.DEFAULT_SIZE, 22, Short.MAX_VALUE))
                .addGap(18, 18, 18))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarPromocionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarPromocionActionPerformed
        // TODO add your handling code here:
        try {
            if (txtCodigo.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "El código es obligatorio.");
                return;
            }
            if (cboPaquete.getSelectedIndex() == -1) {
                JOptionPane.showMessageDialog(this, "No hay paquetes disponibles para asociar.");
                return;
            }

            double valor = Double.parseDouble(txtValorDescuento.getText().trim());
            PaqueteTuristico paqueteSeleccionado = paquetesCombo[cboPaquete.getSelectedIndex()];

            Promocion promo = new Promocion(
                txtCodigo.getText().trim(),
                paqueteSeleccionado,
                cboTipoDescuento.getSelectedItem().toString(),
                valor,
                txtFechaInicio.getText().trim(),
                txtFechaFin.getText().trim(),
                txtDescripcion.getText().trim(),
                cboEstado.getSelectedItem().toString()
            );

            boolean ok = GestionPromocion.instancia.registrar(promo);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Promoción registrada correctamente.");
                limpiarFormulario();
                cargarPromociones();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo registrar (código duplicado o límite alcanzado).");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El valor del descuento debe ser numérico.");
        }
    }//GEN-LAST:event_btnRegistrarPromocionActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        // TODO add your handling code here:
        String codigoOriginal = txtCodigo.getText().trim();
        if (codigoOriginal.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa el código de la promoción a actualizar.");
            return;
        }
        try {
            double valor = Double.parseDouble(txtValorDescuento.getText().trim());
            PaqueteTuristico paqueteSeleccionado = paquetesCombo[cboPaquete.getSelectedIndex()];

            Promocion datosNuevos = new Promocion(
                codigoOriginal,
                paqueteSeleccionado,
                cboTipoDescuento.getSelectedItem().toString(),
                valor,
                txtFechaInicio.getText().trim(),
                txtFechaFin.getText().trim(),
                txtDescripcion.getText().trim(),
                cboEstado.getSelectedItem().toString()
            );

            boolean ok = GestionPromocion.instancia.actualizar(codigoOriginal, datosNuevos);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Promoción actualizada.");
                limpiarFormulario();
                cargarPromociones();
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró la promoción.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El valor del descuento debe ser numérico.");
        }
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // TODO add your handling code here:
        String codigo = txtCodigo.getText().trim();
        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa el código de la promoción a eliminar.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar promoción " + codigo + "?");
        if (confirm == JOptionPane.YES_OPTION) {
            boolean ok = GestionPromocion.instancia.eliminar(codigo);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Promoción eliminada.");
                limpiarFormulario();
                cargarPromociones();
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró la promoción.");
            }
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // TODO add your handling code here:
        String codigo = txtCodigo.getText().trim();
        Promocion p = GestionPromocion.instancia.buscarPorCodigo(codigo);
        if (p == null) {
            JOptionPane.showMessageDialog(this, "Promoción no encontrada.");
            return;
        }

        txtValorDescuento.setText(String.valueOf(p.getValorDescuento()));
        txtFechaInicio.setText(p.getFechaInicio());
        txtFechaFin.setText(p.getFechaFin());
        txtDescripcion.setText(p.getDescripcion());
        cboTipoDescuento.setSelectedItem(p.getTipoDescuento());
        cboEstado.setSelectedItem(p.getEstado());

        for (int i = 0; i < paquetesCombo.length; i++) {
            if (paquetesCombo[i].getCodigo().equalsIgnoreCase(p.getPaqueteAsociado().getCodigo())) {
                cboPaquete.setSelectedIndex(i);
                break;
            }
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // TODO add your handling code here:
        limpiarFormulario();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(frmPromocion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmPromocion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmPromocion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmPromocion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmPromocion().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRegistrarPromocion;
    private javax.swing.JComboBox<String> cboEstado;
    private javax.swing.JComboBox<String> cboPaquete;
    private javax.swing.JComboBox<String> cboTipoDescuento;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblFechaFin;
    private javax.swing.JLabel lblFechaInicio;
    private javax.swing.JLabel lblPaqueteAsociado;
    private javax.swing.JLabel lblPrecioFinal;
    private javax.swing.JLabel lblTipoDescuento;
    private javax.swing.JLabel lblValorDescuento;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtDescripcion;
    private javax.swing.JTextField txtFechaFin;
    private javax.swing.JTextField txtFechaInicio;
    private javax.swing.JTextField txtValorDescuento;
    // End of variables declaration//GEN-END:variables
}
