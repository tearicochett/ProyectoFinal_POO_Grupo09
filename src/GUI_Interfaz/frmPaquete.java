/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI_Interfaz;

import ClaseDestinoTurístico.DestinoTuristico;
import Clases.PaqueteTuristico;
import Clases.Servicio;
import Gestiones.GestionDestino;
import Gestiones.GestionPaquete;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author criscel
 */
public class frmPaquete extends javax.swing.JFrame {
    private DestinoTuristico[] destinosTemp;
    private int contDestinosTemp;

    private Servicio[] serviciosTemp;
    private int contServiciosTemp;

    private DefaultTableModel modeloPaquetes;
    private DefaultTableModel modeloDestinos;
    private DefaultTableModel modeloServicios;
    
    

    
    /**
     * Creates new form frmPaquete
     */
    public frmPaquete() {
        initComponents();
        
        destinosTemp = new DestinoTuristico[10];
        contDestinosTemp = 0;
        serviciosTemp = new Servicio[10];
        contServiciosTemp = 0;

        initTablas();
        cargarComboDestinos();
        cargarPaquetes();
        
    }
    
    private void initTablas() {
        modeloPaquetes = new DefaultTableModel(
        new Object[]{"Código", "Nombre", "Tipo", "Precio", "Salida", "Retorno", "Cupo Máx", "Estado"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    jTable1.setModel(modeloPaquetes);
    jTable1.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

    // Cuando el usuario selecciona una fila, cargar ese paquete completo
    jTable1.getSelectionModel().addListSelectionListener(evt -> {
        if (!evt.getValueIsAdjusting() && jTable1.getSelectedRow() != -1) {
            int fila = jTable1.getSelectedRow();
            String codigo = modeloPaquetes.getValueAt(fila, 0).toString();
            cargarPaqueteEnFormulario(codigo);
        }
    });

    modeloDestinos = new DefaultTableModel(new Object[]{"Destino", "País", "Ciudad"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    jTable2.setModel(modeloDestinos);

    modeloServicios = new DefaultTableModel(new Object[]{"Descripción", "Tipo de Servicio"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    jTable3.setModel(modeloServicios);
    }
    
    private void cargarPaqueteEnFormulario(String codigo) {
    PaqueteTuristico p = GestionPaquete.instancia.buscarPorCodigo(codigo);
    if (p == null) return;

    txtCodigo.setText(p.getCodigo());
    txtNombre.setText(p.getNombre());
    txtDuracion.setText(p.getDuracion());
    txtPrecioPersona.setText(String.valueOf(p.getPrecioPorPersona()));
    txtFechaSalida.setText(p.getFechaSalida());
    txtFechaRetorno.setText(p.getFechaRetorno());
    txtCupoMax.setText(String.valueOf(p.getCupoMaximo()));
    cboTipo.setSelectedItem(p.getTipo());
    cboEstado.setSelectedItem(p.getEstado());

    contDestinosTemp = 0;
    modeloDestinos.setRowCount(0);
    DestinoTuristico[] destinosPaquete = p.getDestinosIncluidos();
    for (int i = 0; i < p.getContadorDestinos(); i++) {
        destinosTemp[contDestinosTemp] = destinosPaquete[i];
        contDestinosTemp++;
        modeloDestinos.addRow(new Object[]{
            destinosPaquete[i].getNombre(), destinosPaquete[i].getPais(), destinosPaquete[i].getCiudad()
        });
    }
    contServiciosTemp = 0;
    modeloServicios.setRowCount(0);
    Servicio[] serviciosPaquete = p.getServiciosIncluidos();
    for (int i = 0; i < p.getContadorServicios(); i++) {
        serviciosTemp[contServiciosTemp] = serviciosPaquete[i];
        contServiciosTemp++;
        modeloServicios.addRow(new Object[]{
            serviciosPaquete[i].getDescripcion(), serviciosPaquete[i].getTipoServicio()
        });
    }
}
    
    
    
    private void cargarComboDestinos() {
        cboDestino.removeAllItems(); 
        DestinoTuristico[] destinos = GestionDestino.instancia.getDestinos();
        int cont = GestionDestino.instancia.getCont();
        for (int i = 0; i < cont; i++) {
            cboDestino.addItem(destinos[i].getNombre());
        }
    }
    private void cargarPaquetes() {
        modeloPaquetes.setRowCount(0);
        PaqueteTuristico[] lista = GestionPaquete.instancia.getPaquetes();
        int cont = GestionPaquete.instancia.getCont();
        for (int i = 0; i < cont; i++) {
            PaqueteTuristico p = lista[i];
            modeloPaquetes.addRow(new Object[]{
                p.getCodigo(), p.getNombre(), p.getTipo(), p.getPrecioPorPersona(),
                p.getFechaSalida(), p.getFechaRetorno(), p.getCupoMaximo(), p.getEstado()
            });
        }
    }
    
    private void limpiarFormulario() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtDuracion.setText("");
        txtPrecioPersona.setText("");
        txtFechaSalida.setText("");
        txtFechaRetorno.setText("");
        txtCupoMax.setText("");

        destinosTemp = new DestinoTuristico[10];
        contDestinosTemp = 0;
        serviciosTemp = new Servicio[10];
        contServiciosTemp = 0;

        modeloDestinos.setRowCount(0);
        modeloServicios.setRowCount(0);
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
        lblNombre = new javax.swing.JLabel();
        lblDuracion = new javax.swing.JLabel();
        lblTipo = new javax.swing.JLabel();
        lblPrecioPersona = new javax.swing.JLabel();
        lblFechaSalida = new javax.swing.JLabel();
        lblFechaRetorno = new javax.swing.JLabel();
        lblCupoMax = new javax.swing.JLabel();
        lblEstado = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtDuracion = new javax.swing.JTextField();
        txtPrecioPersona = new javax.swing.JTextField();
        txtFechaSalida = new javax.swing.JTextField();
        txtFechaRetorno = new javax.swing.JTextField();
        txtCupoMax = new javax.swing.JTextField();
        cboEstado = new javax.swing.JComboBox<>();
        cboTipo = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        cboDestino = new javax.swing.JComboBox<>();
        btnAgregarDestino = new javax.swing.JButton();
        btnQuitarDestino = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        btnRegistrarPaquete = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtDescripcion = new javax.swing.JTextArea();
        lblTipoServicio = new javax.swing.JLabel();
        cboTipoServicio = new javax.swing.JComboBox<>();
        btnAgregarServicio = new javax.swing.JButton();
        btnQuitarServicio = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTable3 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblCodigo.setText("Código");

        lblNombre.setText("Nombre");

        lblDuracion.setText("Duración");

        lblTipo.setText("Tipo");

        lblPrecioPersona.setText("Precio x Persona");

        lblFechaSalida.setText("Fecha Salida");

        lblFechaRetorno.setText("Fecha Retorno");

        lblCupoMax.setText("Cupo Máximo");

        lblEstado.setText("Estado");

        txtCodigo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCodigoActionPerformed(evt);
            }
        });

        txtPrecioPersona.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPrecioPersonaActionPerformed(evt);
            }
        });

        cboEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Activo", "Agotado", "Cancelado" }));

        cboTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nacional", "Internacional", "Aventura", "Relax", "Cultural" }));
        cboTipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboTipoActionPerformed(evt);
            }
        });

        jLabel1.setText("Destinos Incluidos");

        jLabel2.setText("Elegir destino");

        btnAgregarDestino.setText("Agregar Destino");
        btnAgregarDestino.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarDestinoActionPerformed(evt);
            }
        });

        btnQuitarDestino.setText("Quitar Destino");
        btnQuitarDestino.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarDestinoActionPerformed(evt);
            }
        });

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
        jScrollPane1.setViewportView(jTable2);

        btnRegistrarPaquete.setText("Registrar paquete");
        btnRegistrarPaquete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarPaqueteActionPerformed(evt);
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

        jLabel3.setText("Paquetes Registrados");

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
        jScrollPane2.setViewportView(jTable1);

        jLabel4.setText("Servicios Incluidos");

        jLabel5.setText("Descripción");

        txtDescripcion.setColumns(20);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setRows(5);
        txtDescripcion.setWrapStyleWord(true);
        jScrollPane3.setViewportView(txtDescripcion);

        lblTipoServicio.setText("Tipo de Servicio");

        cboTipoServicio.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Vuelo", "Hotel", "Traslado", "Visita Guiada", "Seguro de Viaje" }));

        btnAgregarServicio.setText("Agregar");
        btnAgregarServicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarServicioActionPerformed(evt);
            }
        });

        btnQuitarServicio.setText("Quitar");
        btnQuitarServicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarServicioActionPerformed(evt);
            }
        });

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        jTable3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane4.setViewportView(jTable3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDuracion)
                    .addComponent(lblNombre)
                    .addComponent(lblCodigo)
                    .addComponent(lblTipo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cboTipo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtDuracion)
                    .addComponent(txtNombre)
                    .addComponent(txtCodigo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(lblEstado)
                        .addGap(147, 147, 147))
                    .addComponent(txtFechaSalida, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblPrecioPersona)
                            .addComponent(lblFechaSalida)
                            .addComponent(lblFechaRetorno)
                            .addComponent(lblCupoMax))
                        .addGap(45, 45, 45)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtCupoMax)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                    .addComponent(txtFechaRetorno, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(1, 1, 1)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(cboEstado, 0, 106, Short.MAX_VALUE)
                                .addComponent(txtPrecioPersona)))))
                .addGap(82, 82, 82))
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1)
                    .addComponent(jLabel1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(34, 34, 34)
                        .addComponent(cboDestino, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(55, 55, 55)
                        .addComponent(btnAgregarDestino)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnQuitarDestino))
                    .addComponent(jLabel4)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblTipoServicio)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                                .addComponent(cboTipoServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnAgregarServicio)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnQuitarServicio))))
                    .addComponent(jScrollPane2)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnRegistrarPaquete)
                            .addComponent(jLabel3))
                        .addGap(34, 34, 34)
                        .addComponent(btnActualizar)
                        .addGap(53, 53, 53)
                        .addComponent(btnEliminar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnBuscar))
                    .addComponent(jScrollPane4))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCodigo)
                    .addComponent(lblPrecioPersona)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPrecioPersona, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombre)
                    .addComponent(lblFechaSalida)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFechaSalida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDuracion)
                    .addComponent(lblFechaRetorno)
                    .addComponent(txtDuracion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFechaRetorno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTipo)
                    .addComponent(lblCupoMax)
                    .addComponent(txtCupoMax, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEstado)
                    .addComponent(cboEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addComponent(jLabel1)
                .addGap(9, 9, 9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregarDestino)
                    .addComponent(btnQuitarDestino)
                    .addComponent(cboDestino, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrarPaquete)
                    .addComponent(btnActualizar)
                    .addComponent(btnEliminar)
                    .addComponent(btnBuscar))
                .addGap(19, 19, 19)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lblTipoServicio)
                                .addComponent(cboTipoServicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(btnAgregarServicio)
                                .addComponent(btnQuitarServicio)))
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cboTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboTipoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboTipoActionPerformed

    private void btnQuitarServicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarServicioActionPerformed
        // TODO add your handling code here:
        int fila = jTable3.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un servicio de la lista.");
            return;
        }
        for (int j = fila; j < contServiciosTemp - 1; j++) {
            serviciosTemp[j] = serviciosTemp[j + 1];
        }
        serviciosTemp[contServiciosTemp - 1] = null;
        contServiciosTemp--;
        modeloServicios.removeRow(fila);
    }//GEN-LAST:event_btnQuitarServicioActionPerformed

    private void txtPrecioPersonaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPrecioPersonaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPrecioPersonaActionPerformed

    private void txtCodigoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodigoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodigoActionPerformed

    private void btnAgregarDestinoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarDestinoActionPerformed
        // TODO add your handling code here:
        if (cboDestino.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "No hay destinos disponibles para elegir.");
            return;
        }
        String nombreDestino = cboDestino.getSelectedItem().toString();

        // Validar que no esté repetido
        for (int i = 0; i < contDestinosTemp; i++) {
            if (destinosTemp[i].getNombre().equalsIgnoreCase(nombreDestino)) {
                JOptionPane.showMessageDialog(this, "Ese destino ya está incluido en el paquete.");
                return;
            }
        }

        if (contDestinosTemp >= destinosTemp.length) {
            JOptionPane.showMessageDialog(this, "Límite de destinos alcanzado.");
            return;
        }

        DestinoTuristico destino = GestionDestino.instancia.buscarPorNombre(nombreDestino);
        if (destino == null) {
            JOptionPane.showMessageDialog(this, "Destino no encontrado.");
            return;
        }

        destinosTemp[contDestinosTemp] = destino;
        contDestinosTemp++;
        modeloDestinos.addRow(new Object[]{destino.getNombre(), destino.getPais(), destino.getCiudad()});
        
        
    }//GEN-LAST:event_btnAgregarDestinoActionPerformed

    private void btnAgregarServicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarServicioActionPerformed
        // TODO add your handling code here:
        String descripcion = txtDescripcion.getText().trim();
        String tipoServicio = cboTipoServicio.getSelectedItem().toString();

        if (descripcion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa una descripción del servicio.");
            return;
        }
        if (contServiciosTemp >= serviciosTemp.length) {
            JOptionPane.showMessageDialog(this, "Límite de servicios alcanzado.");
            return;
        }

        Servicio s = new Servicio(descripcion, tipoServicio);
        serviciosTemp[contServiciosTemp] = s;
        contServiciosTemp++;
        modeloServicios.addRow(new Object[]{descripcion, tipoServicio});
        txtDescripcion.setText("");
    }//GEN-LAST:event_btnAgregarServicioActionPerformed

    private void btnQuitarDestinoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarDestinoActionPerformed
        // TODO add your handling code here:
        int fila = jTable2.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un destino de la lista.");
            return;
        }
        for (int j = fila; j < contDestinosTemp - 1; j++) {
            destinosTemp[j] = destinosTemp[j + 1];
        }
        destinosTemp[contDestinosTemp - 1] = null;
        contDestinosTemp--;
        modeloDestinos.removeRow(fila);
        
    }//GEN-LAST:event_btnQuitarDestinoActionPerformed

    private void btnRegistrarPaqueteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarPaqueteActionPerformed
        // TODO add your handling code here:
        try {
            if (txtCodigo.getText().trim().isEmpty() || txtNombre.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Código y Nombre son obligatorios.");
                return;
            }
            if (contDestinosTemp == 0) {
                JOptionPane.showMessageDialog(this, "Agrega al menos un destino.");
                return;
            }

            int cupoMax = Integer.parseInt(txtCupoMax.getText().trim());
            double precio = Double.parseDouble(txtPrecioPersona.getText().trim());

            PaqueteTuristico paquete = new PaqueteTuristico(
                txtCodigo.getText().trim(),
                txtNombre.getText().trim(),
                txtDuracion.getText().trim(),
                cboTipo.getSelectedItem().toString(),
                precio,
                txtFechaSalida.getText().trim(),
                txtFechaRetorno.getText().trim(),
                cupoMax,
                cupoMax, // cupoDisponible = cupoMaximo al registrar
                cboEstado.getSelectedItem().toString()
            );

            for (int i = 0; i < contDestinosTemp; i++) {
                paquete.agregarDestino(destinosTemp[i]);
            }
            for (int i = 0; i < contServiciosTemp; i++) {
                paquete.agregarServicio(serviciosTemp[i]);
            }

            boolean ok = GestionPaquete.instancia.registrar(paquete);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Paquete registrado correctamente.");
                limpiarFormulario();
                cargarPaquetes();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo registrar (código duplicado o límite alcanzado).");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Precio y Cupo Máximo deben ser numéricos.");
        }
        
    }//GEN-LAST:event_btnRegistrarPaqueteActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        // TODO add your handling code here:
        String codigoOriginal = txtCodigo.getText().trim();
        if (codigoOriginal.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa el código del paquete a actualizar.");
            return;
        }
        try {
            int cupoMax = Integer.parseInt(txtCupoMax.getText().trim());
            double precio = Double.parseDouble(txtPrecioPersona.getText().trim());

            PaqueteTuristico datosNuevos = new PaqueteTuristico(
                codigoOriginal,
                txtNombre.getText().trim(),
                txtDuracion.getText().trim(),
                cboTipo.getSelectedItem().toString(),
                precio,
                txtFechaSalida.getText().trim(),
                txtFechaRetorno.getText().trim(),
                cupoMax,
                cupoMax,
                cboEstado.getSelectedItem().toString()
            );

            for (int i = 0; i < contDestinosTemp; i++) {
                datosNuevos.agregarDestino(destinosTemp[i]);
            }
            for (int i = 0; i < contServiciosTemp; i++) {
                datosNuevos.agregarServicio(serviciosTemp[i]);
            }

            boolean ok = GestionPaquete.instancia.actualizar(codigoOriginal, datosNuevos);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Paquete actualizado.");
                limpiarFormulario();
                cargarPaquetes();
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró el paquete.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Precio y Cupo Máximo deben ser numéricos.");
        }
        
        
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // TODO add your handling code here:
        String codigo = txtCodigo.getText().trim();
        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa el código del paquete a eliminar.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar paquete " + codigo + "?");
        if (confirm == JOptionPane.YES_OPTION) {
            boolean ok = GestionPaquete.instancia.eliminar(codigo);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Paquete eliminado.");
                limpiarFormulario();
                cargarPaquetes();
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró el paquete.");
            }
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // TODO add your handling code here:
        String codigo = txtCodigo.getText().trim();
        PaqueteTuristico p = GestionPaquete.instancia.buscarPorCodigo(codigo);
        if (p == null) {
            JOptionPane.showMessageDialog(this, "Paquete no encontrado.");
            return;
        }

        txtNombre.setText(p.getNombre());
        txtDuracion.setText(p.getDuracion());
        txtPrecioPersona.setText(String.valueOf(p.getPrecioPorPersona()));
        txtFechaSalida.setText(p.getFechaSalida());
        txtFechaRetorno.setText(p.getFechaRetorno());
        txtCupoMax.setText(String.valueOf(p.getCupoMaximo()));
        cboTipo.setSelectedItem(p.getTipo());
        cboEstado.setSelectedItem(p.getEstado());

        // Cargar destinos del paquete encontrado
        contDestinosTemp = 0;
        modeloDestinos.setRowCount(0);
        DestinoTuristico[] destinosPaquete = p.getDestinosIncluidos();
        for (int i = 0; i < p.getContadorDestinos(); i++) {
            destinosTemp[contDestinosTemp] = destinosPaquete[i];
            contDestinosTemp++;
            modeloDestinos.addRow(new Object[]{
                destinosPaquete[i].getNombre(), destinosPaquete[i].getPais(), destinosPaquete[i].getCiudad()
            });
        }

        // Cargar servicios del paquete encontrado
        contServiciosTemp = 0;
        modeloServicios.setRowCount(0);
        Servicio[] serviciosPaquete = p.getServiciosIncluidos();
        for (int i = 0; i < p.getContadorServicios(); i++) {
            serviciosTemp[contServiciosTemp] = serviciosPaquete[i];
            contServiciosTemp++;
            modeloServicios.addRow(new Object[]{
                serviciosPaquete[i].getDescripcion(), serviciosPaquete[i].getTipoServicio()
            });
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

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
            java.util.logging.Logger.getLogger(frmPaquete.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmPaquete.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmPaquete.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmPaquete.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmPaquete().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnAgregarDestino;
    private javax.swing.JButton btnAgregarServicio;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnQuitarDestino;
    private javax.swing.JButton btnQuitarServicio;
    private javax.swing.JButton btnRegistrarPaquete;
    private javax.swing.JComboBox<String> cboDestino;
    private javax.swing.JComboBox<String> cboEstado;
    private javax.swing.JComboBox<String> cboTipo;
    private javax.swing.JComboBox<String> cboTipoServicio;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable jTable3;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblCupoMax;
    private javax.swing.JLabel lblDuracion;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblFechaRetorno;
    private javax.swing.JLabel lblFechaSalida;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPrecioPersona;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JLabel lblTipoServicio;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtCupoMax;
    private javax.swing.JTextArea txtDescripcion;
    private javax.swing.JTextField txtDuracion;
    private javax.swing.JTextField txtFechaRetorno;
    private javax.swing.JTextField txtFechaSalida;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecioPersona;
    // End of variables declaration//GEN-END:variables
}
