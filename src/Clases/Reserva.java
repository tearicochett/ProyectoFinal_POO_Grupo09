/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import ClaseEmpleado.Empleado;

/**
 *
 * @author criscel
 */
public class Reserva {
    public static final double DESCUENTO_MENOR = 0.20; 
    public static final double PORCENTAJE_MINIMO_CONFIRMACION = 0.50; 

    
    private String fechaReserva;
    private String codigoReserva;
    private PaqueteTuristico paquete;

    private Cliente[] clientes;
    private int contClientes;

    private int cantAdultos;
    private int cantMenores;

    private double precioTotal;
    private String estado;

    private Pago[] pagos;
    private int contPagos;
    private Empleado empleadoRegistro;
    
    
    

    public Reserva(String codigoReserva, PaqueteTuristico paquete, int cantAdultos, int cantMenores, Empleado empleadoRegistro, String fechaReserva) {
        this.codigoReserva = codigoReserva;
        this.paquete = paquete;
        this.cantAdultos = cantAdultos;
        this.cantMenores = cantMenores;
        this.estado = "Pendiente";
        
        this.fechaReserva = fechaReserva;
        
        this.clientes = new Cliente[20];
        this.contClientes = 0;

        this.pagos = new Pago[20];
        this.contPagos = 0;

        this.precioTotal = calcularPrecioTotal();
        this.empleadoRegistro = empleadoRegistro;
    }


    public boolean agregarCliente(Cliente cliente) {
        if (contClientes >= clientes.length) return false;
        clientes[contClientes] = cliente;
        contClientes++;
        return true;
    }

    public Cliente[] getClientes() { return clientes; }
    public int getContClientes() { return contClientes; }


    public double calcularPrecioTotal() {
        double precioBase = paquete.getPrecioPorPersona();
        double totalAdultos = cantAdultos * precioBase;
        double totalMenores = cantMenores * precioBase * (1 - DESCUENTO_MENOR);
        return totalAdultos + totalMenores;
    }


    public boolean agregarPago(Pago pago) {
        if (contPagos >= pagos.length) return false;
        pagos[contPagos] = pago;
        contPagos++;
        actualizarEstado();
        return true;
    }

    public double getTotalPagado() {
        double total = 0;
        for (int i = 0; i < contPagos; i++) {
            total += pagos[i].getMonto();
        }
        return total;
    }
    public double getSaldoPendiente() {
        return precioTotal - getTotalPagado();
    }
    private void actualizarEstado() {
        double montoMinimo = precioTotal * PORCENTAJE_MINIMO_CONFIRMACION;
        if (getTotalPagado() >= montoMinimo) {
            this.estado = "Confirmada";
        }
    }

    public Pago[] getPagos() { return pagos; }
    public int getContPagos() { return contPagos; }

    
    
    
    public String getFechaReserva() { 
        return fechaReserva; }
    public void setFechaReserva(String fechaReserva) { 
        this.fechaReserva = fechaReserva; }
    public String getCodigoReserva() { 
        return codigoReserva; }
    public void setCodigoReserva(String codigoReserva) { 
        this.codigoReserva = codigoReserva; }
    public PaqueteTuristico getPaquete() { 
        return paquete; }
    public void setPaquete(PaqueteTuristico paquete) { 
        this.paquete = paquete; }
    public int getCantAdultos() { 
        return cantAdultos; }
    public void setCantAdultos(int cantAdultos) { 
        this.cantAdultos = cantAdultos; this.precioTotal = calcularPrecioTotal(); }
    public int getCantMenores() { 
        return cantMenores; }
    public void setCantMenores(int cantMenores) { 
        this.cantMenores = cantMenores; this.precioTotal = calcularPrecioTotal(); }
    public double getPrecioTotal() { 
        return precioTotal; }
    public String getEstado() { 
        return estado; }
    public void setEstado(String estado) { 
        this.estado = estado; }
    public Empleado getEmpleadoRegistro() { 
        return empleadoRegistro; }
    public void setEmpleadoRegistro(Empleado empleadoRegistro) { 
        this.empleadoRegistro = empleadoRegistro; }
    public String dataReserva() {
        String reporte = "Código Reserva: " + codigoReserva + "\n"
            + "Paquete: " + paquete.getNombre() + "\n"
            + "Adultos: " + cantAdultos + " | Menores: " + cantMenores + "\n"
            + "Precio Total: " + precioTotal + "\n"
            + "Total Pagado: " + getTotalPagado() + "\n"
            + "Saldo Pendiente: " + getSaldoPendiente() + "\n"
            + "Estado: " + estado + "\n"
            + "Asesor: " + (empleadoRegistro != null ? empleadoRegistro.getNombre() + " " + empleadoRegistro.getApellido() : "N/A") + "\n"
            + "Clientes: ";
        for (int i = 0; i < contClientes; i++) {
            reporte += clientes[i].getNombreCompleto() + (i < contClientes - 1 ? ", " : "");
        }
        return reporte;
    }
}
