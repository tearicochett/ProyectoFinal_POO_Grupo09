/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI_Interfaz;

import ClaseEmpleado.Empleado;
import Clases.Cliente;
import Clases.Pago;
import Clases.PaqueteTuristico;
import Clases.Reserva;
import Clases.Sesion;
import Gestiones.GestionCliente;
import Gestiones.GestionPaquete;
import Gestiones.GestionReserva;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author criscel
 */
public class frmReserva extends javax.swing.JFrame {
    private PaqueteTuristico[] paquetesCombo;
    private Cliente[] clientesCombo;

    private Cliente[] clientesGrupoTemp;
    private int contClientesGrupoTemp;

    private Reserva reservaActual; 

    private DefaultTableModel modeloClientesGrupo;
    private DefaultTableModel modeloReservas;
    /**
     * Creates new form frmReserva
     */
    public frmReserva() {
        initComponents();
        lblSaldoPendiente.setPreferredSize(new java.awt.Dimension(150, lblSaldoPendiente.getPreferredSize().height));
        lblSaldoPendiente.setMinimumSize(new java.awt.Dimension(150, lblSaldoPendiente.getPreferredSize().height));
        clientesGrupoTemp = new Cliente[20];
        contClientesGrupoTemp = 0;

        initTablas();
        cargarComboPaquetes();
        cargarComboClientes();
        cargarCombosPago();
        cargarReservas();
        
        txtAdultos.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) { actualizarPrecioTotal(); }
            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) { actualizarPrecioTotal(); }
            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) { actualizarPrecioTotal(); }
        });
        txtMenores.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) { actualizarPrecioTotal(); }
            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) { actualizarPrecioTotal(); }
            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) { actualizarPrecioTotal(); }
        });
        
        
    }
    private void initTablas() {
        modeloClientesGrupo = new DefaultTableModel(new Object[]{"DNI/Pasaporte", "Nombre"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        jTable1.setModel(modeloClientesGrupo);

        modeloReservas = new DefaultTableModel(
            new Object[]{"Código", "Paquete", "Pasajeros", "Total", "Saldo", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        jTable2.setModel(modeloReservas);
        jTable2.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        jTable2.getSelectionModel().addListSelectionListener(evt -> {
    if (!evt.getValueIsAdjusting() && jTable2.getSelectedRow() != -1) {
        try {
            int fila = jTable2.getSelectedRow();
            String codigo = modeloReservas.getValueAt(fila, 0).toString();
            cargarReservaEnFormulario(codigo);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
});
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
        actualizarCupoDisponible();
    }
    
    private void cargarComboClientes() {
        cboClientes.removeAllItems();
        Cliente[] lista = GestionCliente.instancia.getClientes();
        int cont = GestionCliente.instancia.getCont();
        clientesCombo = new Cliente[cont];
        for (int i = 0; i < cont; i++) {
            clientesCombo[i] = lista[i];
            cboClientes.addItem(lista[i].getDniPasaporte() + " - " + lista[i].getNombreCompleto());
        }
    }
    
    private void cargarReservas() {
        modeloReservas.setRowCount(0);
        Reserva[] lista = GestionReserva.instancia.getReservas();
        int cont = GestionReserva.instancia.getCont();
        for (int i = 0; i < cont; i++) {
            Reserva r = lista[i];
            modeloReservas.addRow(new Object[]{
                r.getCodigoReserva(), r.getPaquete().getNombre(),
                r.getCantAdultos() + "A + " + r.getCantMenores() + "M",
                r.getPrecioTotal(), r.getSaldoPendiente(), r.getEstado()
            });
        }
    }
    
    private void cboPaqueteActionPerformed(java.awt.event.ActionEvent evt) {
        actualizarCupoDisponible();
    }
    
    private void actualizarCupoDisponible() {
        if (cboPaquete.getSelectedIndex() == -1 || paquetesCombo.length == 0) return;
        PaqueteTuristico p = paquetesCombo[cboPaquete.getSelectedIndex()];
        txtCupoDisponible.setText(String.valueOf(p.getCupoDisponible()));
        actualizarPrecioTotal();
    }
    
    private void actualizarPrecioTotal() {
        try {
            if (cboPaquete.getSelectedIndex() == -1) return;
            PaqueteTuristico p = paquetesCombo[cboPaquete.getSelectedIndex()];
            int adultos = Integer.parseInt(txtAdultos.getText().trim());
            int menores = Integer.parseInt(txtMenores.getText().trim());

            double totalAdultos = adultos * p.getPrecioPorPersona();
            double totalMenores = menores * p.getPrecioPorPersona() * (1 - Reserva.DESCUENTO_MENOR);
            double total = totalAdultos + totalMenores;

            txtPrecioTotal.setText(String.format("%.2f", total));
        } catch (NumberFormatException e) {
            txtPrecioTotal.setText("");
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
        jLabel7 = new javax.swing.JLabel();
        txtCodigoReserva = new javax.swing.JTextField();
        txtCupoDisponible = new javax.swing.JTextField();
        txtAdultos = new javax.swing.JTextField();
        cboPaquete = new javax.swing.JComboBox<>();
        txtMenores = new javax.swing.JTextField();
        txtPrecioTotal = new javax.swing.JTextField();
        txtEstado = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        cboClientes = new javax.swing.JComboBox<>();
        btnAgregarCliente = new javax.swing.JButton();
        btnQuitarCliente = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jSeparator1 = new javax.swing.JSeparator();
        btnRegistrarReserva = new javax.swing.JButton();
        btnEliminarReserva = new javax.swing.JButton();
        btnBuscarReserva = new javax.swing.JButton();
        btnLimpiarReserva = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txtMonto = new javax.swing.JTextField();
        txtFechaPago = new javax.swing.JTextField();
        cboMetodoPago = new javax.swing.JComboBox<>();
        cboTipoPago = new javax.swing.JComboBox<>();
        jLabel14 = new javax.swing.JLabel();
        lblSaldoPendiente = new javax.swing.JLabel();
        btnRegistrarPago = new javax.swing.JButton();
        jLabel16 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("Código Reserva");

        jLabel2.setText("Paquete");

        jLabel3.setText("Cupo disponible");

        jLabel4.setText("N° Adultos");

        jLabel5.setText("N° Menores");

        jLabel6.setText("Precio total");

        jLabel7.setText("Estado");

        jLabel8.setText("Clientes del grupo");

        btnAgregarCliente.setText("Agregar cliente");
        btnAgregarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarClienteActionPerformed(evt);
            }
        });

        btnQuitarCliente.setText("Quitar");
        btnQuitarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarClienteActionPerformed(evt);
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

        btnRegistrarReserva.setText("Registrar reserva");
        btnRegistrarReserva.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarReservaActionPerformed(evt);
            }
        });

        btnEliminarReserva.setText("Eliminar");
        btnEliminarReserva.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarReservaActionPerformed(evt);
            }
        });

        btnBuscarReserva.setText("Buscar");
        btnBuscarReserva.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarReservaActionPerformed(evt);
            }
        });

        btnLimpiarReserva.setText("Limpiar");
        btnLimpiarReserva.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarReservaActionPerformed(evt);
            }
        });

        jLabel9.setText("Registrar pago");

        jLabel10.setText("Monto");

        jLabel11.setText("Método de pago");

        jLabel12.setText("Fecha");

        jLabel13.setText("Tipo");

        cboMetodoPago.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboMetodoPagoActionPerformed(evt);
            }
        });

        jLabel14.setText("Saldo pendiente");

        lblSaldoPendiente.setText("...");

        btnRegistrarPago.setText("Registrar pago");
        btnRegistrarPago.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarPagoActionPerformed(evt);
            }
        });

        jLabel16.setText("Reservas registradas");

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane2.setViewportView(jTable2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1)
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cboClientes, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(31, 31, 31)
                                .addComponent(btnAgregarCliente)
                                .addGap(18, 18, 18)
                                .addComponent(btnQuitarCliente))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(btnRegistrarReserva)
                                    .addGap(18, 18, 18)
                                    .addComponent(btnEliminarReserva)
                                    .addGap(18, 18, 18)
                                    .addComponent(btnBuscarReserva)
                                    .addGap(18, 18, 18)
                                    .addComponent(btnLimpiarReserva))
                                .addComponent(jLabel8)
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel7)
                                        .addComponent(jLabel6)
                                        .addComponent(jLabel5)
                                        .addComponent(jLabel4)
                                        .addComponent(jLabel3)
                                        .addComponent(jLabel2)
                                        .addComponent(jLabel1))
                                    .addGap(27, 27, 27)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtEstado)
                                        .addComponent(txtPrecioTotal)
                                        .addComponent(txtMenores)
                                        .addComponent(txtAdultos)
                                        .addComponent(txtCupoDisponible)
                                        .addComponent(cboPaquete, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(txtCodigoReserva)))
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 458, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(32, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel16)
                            .addComponent(btnRegistrarPago)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel14)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblSaldoPendiente, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane2)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel11)
                                    .addComponent(jLabel12)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel13))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cboTipoPago, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtMonto)
                                    .addComponent(txtFechaPago)
                                    .addComponent(cboMetodoPago, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtCodigoReserva, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cboPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtCupoDisponible, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtAdultos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtMenores, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtPrecioTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboClientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAgregarCliente)
                    .addComponent(btnQuitarCliente))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrarReserva)
                    .addComponent(btnEliminarReserva)
                    .addComponent(btnBuscarReserva)
                    .addComponent(btnLimpiarReserva))
                .addGap(18, 18, 18)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel9)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtMonto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(cboMetodoPago, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(txtFechaPago, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(cboTipoPago, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(lblSaldoPendiente))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnRegistrarPago)
                .addGap(18, 18, 18)
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAgregarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarClienteActionPerformed
        // TODO add your handling code here:
        if (cboClientes.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "No hay clientes disponibles.");
            return;
        }
        Cliente cliente = clientesCombo[cboClientes.getSelectedIndex()];

        for (int i = 0; i < contClientesGrupoTemp; i++) {
            if (clientesGrupoTemp[i].getDniPasaporte().equalsIgnoreCase(cliente.getDniPasaporte())) {
                JOptionPane.showMessageDialog(this, "Ese cliente ya está en el grupo.");
                return;
            }
        }

        if (contClientesGrupoTemp >= clientesGrupoTemp.length) {
            JOptionPane.showMessageDialog(this, "Límite de clientes en el grupo alcanzado.");
            return;
        }

        clientesGrupoTemp[contClientesGrupoTemp] = cliente;
        contClientesGrupoTemp++;
        modeloClientesGrupo.addRow(new Object[]{cliente.getDniPasaporte(), cliente.getNombreCompleto()});
        
        
    }//GEN-LAST:event_btnAgregarClienteActionPerformed

    private void btnQuitarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarClienteActionPerformed
        // TODO add your handling code here:
        int fila = jTable1.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un cliente de la lista.");
            return;
        }
        for (int j = fila; j < contClientesGrupoTemp - 1; j++) {
            clientesGrupoTemp[j] = clientesGrupoTemp[j + 1];
        }
        clientesGrupoTemp[contClientesGrupoTemp - 1] = null;
        contClientesGrupoTemp--;
        modeloClientesGrupo.removeRow(fila);
    }//GEN-LAST:event_btnQuitarClienteActionPerformed

    private void btnRegistrarReservaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarReservaActionPerformed
        // TODO add your handling code here:
        try {
        if (txtCodigoReserva.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El código de reserva es obligatorio.");
            return;
        }
        if (contClientesGrupoTemp == 0) {
            JOptionPane.showMessageDialog(this, "Agrega al menos un cliente al grupo.");
            return;
        }
        if (cboPaquete.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un paquete.");
            return;
        }
        int adultos = Integer.parseInt(txtAdultos.getText().trim());
        int menores = Integer.parseInt(txtMenores.getText().trim());
        if (adultos + menores <= 0) {
            JOptionPane.showMessageDialog(this, "Debe haber al menos un pasajero.");
            return;
        }
        PaqueteTuristico paquete = paquetesCombo[cboPaquete.getSelectedIndex()];
        Empleado empleadoActual = Sesion.getEmpleadoActual();

        // Fecha actual del sistema, formateada igual que el resto del proyecto (dd/mm/aaaa)
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
        String fechaReserva = sdf.format(new java.util.Date());

        Reserva reserva = new Reserva(
            txtCodigoReserva.getText().trim(), paquete, adultos, menores, empleadoActual, fechaReserva
        );

        for (int i = 0; i < contClientesGrupoTemp; i++) {
            reserva.agregarCliente(clientesGrupoTemp[i]);
        }
        boolean ok = GestionReserva.instancia.registrar(reserva);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Reserva registrada correctamente.");
            limpiarFormulario();
            cargarReservas();
            actualizarCupoDisponible();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo registrar (código duplicado, cupo insuficiente o límite alcanzado).");
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Adultos y Menores deben ser numéricos.");
    }
    }//GEN-LAST:event_btnRegistrarReservaActionPerformed

    private void btnEliminarReservaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarReservaActionPerformed
        // TODO add your handling code here:
        String codigo = txtCodigoReserva.getText().trim();
        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa el código de la reserva a eliminar.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar reserva " + codigo + "? Se liberará el cupo.");
        if (confirm == JOptionPane.YES_OPTION) {
            boolean ok = GestionReserva.instancia.eliminar(codigo);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Reserva eliminada.");
                limpiarFormulario();
                cargarReservas();
                actualizarCupoDisponible();
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró la reserva.");
            }
        }
    }//GEN-LAST:event_btnEliminarReservaActionPerformed

    private void btnBuscarReservaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarReservaActionPerformed
        // TODO add your handling code here:
        String codigo = txtCodigoReserva.getText().trim();
        Reserva r = GestionReserva.instancia.buscarPorCodigo(codigo);
        if (r == null) {
            JOptionPane.showMessageDialog(this, "Reserva no encontrada.");
            return;
        }
        cargarReservaEnFormulario(codigo);
    }//GEN-LAST:event_btnBuscarReservaActionPerformed

    private void btnRegistrarPagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarPagoActionPerformed
        // TODO add your handling code here:
        if (reservaActual == null) {
            JOptionPane.showMessageDialog(this, "Busca o selecciona una reserva primero.");
            return;
        }
        try {
            double monto = Double.parseDouble(txtMonto.getText().trim());
            if (monto <= 0) {
                JOptionPane.showMessageDialog(this, "El monto debe ser mayor a 0.");
                return;
            }
            if (monto > reservaActual.getSaldoPendiente()) {
                JOptionPane.showMessageDialog(this, "El monto excede el saldo pendiente.");
                return;
            }

            Pago pago = new Pago(
                monto,
                cboMetodoPago.getSelectedItem().toString(),
                txtFechaPago.getText().trim(),
                cboTipoPago.getSelectedItem().toString()
            );

            reservaActual.agregarPago(pago);

            JOptionPane.showMessageDialog(this, "Pago registrado. Estado actual: " + reservaActual.getEstado());
            txtMonto.setText("");
            txtFechaPago.setText("");
            txtEstado.setText(reservaActual.getEstado());
            lblSaldoPendiente.setText("S/ " + String.format("%.2f", reservaActual.getSaldoPendiente()));
            cargarReservas();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El monto debe ser numérico.");
        }
    }//GEN-LAST:event_btnRegistrarPagoActionPerformed

    private void btnLimpiarReservaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarReservaActionPerformed
        // TODO add your handling code here:
        limpiarFormulario();
    }//GEN-LAST:event_btnLimpiarReservaActionPerformed

    private void cboMetodoPagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboMetodoPagoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboMetodoPagoActionPerformed

    private void cargarCombosPago() {
    cboMetodoPago.removeAllItems();
    cboMetodoPago.addItem("Efectivo");
    cboMetodoPago.addItem("Tarjeta");
    cboMetodoPago.addItem("Transferencia");

    cboTipoPago.removeAllItems();
    cboTipoPago.addItem("Adelanto");
    cboTipoPago.addItem("Saldo");
}
    
    private void cargarReservaEnFormulario(String codigo) {
        Reserva r = GestionReserva.instancia.buscarPorCodigo(codigo);
        if (r == null) return;

        reservaActual = r;
        txtCodigoReserva.setText(r.getCodigoReserva());
        txtAdultos.setText(String.valueOf(r.getCantAdultos()));
        txtMenores.setText(String.valueOf(r.getCantMenores()));
        txtPrecioTotal.setText(String.valueOf(r.getPrecioTotal()));
        txtEstado.setText(r.getEstado());

        for (int i = 0; i < paquetesCombo.length; i++) {
            if (paquetesCombo[i].getCodigo().equalsIgnoreCase(r.getPaquete().getCodigo())) {
                cboPaquete.setSelectedIndex(i);
                break;
            }
        }
        contClientesGrupoTemp = 0;
        modeloClientesGrupo.setRowCount(0);
        Cliente[] clientesReserva = r.getClientes();
        for (int i = 0; i < r.getContClientes(); i++) {
            clientesGrupoTemp[contClientesGrupoTemp] = clientesReserva[i];
            contClientesGrupoTemp++;
            modeloClientesGrupo.addRow(new Object[]{
                clientesReserva[i].getDniPasaporte(), clientesReserva[i].getNombreCompleto()
            });
        }
        lblSaldoPendiente.setText("S/ " + String.format("%.2f", r.getSaldoPendiente()));
    }
    
    private void limpiarFormulario() {
        txtCodigoReserva.setText("");
        txtAdultos.setText("");
        txtMenores.setText("");
        txtPrecioTotal.setText("");
        txtEstado.setText("");
        contClientesGrupoTemp = 0;
        modeloClientesGrupo.setRowCount(0);
        reservaActual = null;
        lblSaldoPendiente.setText("S/ 0.00");
    }    
    
    
    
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
            java.util.logging.Logger.getLogger(frmReserva.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmReserva.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmReserva.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmReserva.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmReserva().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarCliente;
    private javax.swing.JButton btnBuscarReserva;
    private javax.swing.JButton btnEliminarReserva;
    private javax.swing.JButton btnLimpiarReserva;
    private javax.swing.JButton btnQuitarCliente;
    private javax.swing.JButton btnRegistrarPago;
    private javax.swing.JButton btnRegistrarReserva;
    private javax.swing.JComboBox<String> cboClientes;
    private javax.swing.JComboBox<String> cboMetodoPago;
    private javax.swing.JComboBox<String> cboPaquete;
    private javax.swing.JComboBox<String> cboTipoPago;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JLabel lblSaldoPendiente;
    private javax.swing.JTextField txtAdultos;
    private javax.swing.JTextField txtCodigoReserva;
    private javax.swing.JTextField txtCupoDisponible;
    private javax.swing.JTextField txtEstado;
    private javax.swing.JTextField txtFechaPago;
    private javax.swing.JTextField txtMenores;
    private javax.swing.JTextField txtMonto;
    private javax.swing.JTextField txtPrecioTotal;
    // End of variables declaration//GEN-END:variables
}
