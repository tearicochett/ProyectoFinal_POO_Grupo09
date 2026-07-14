/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author criscel
 */
public class Promocion {
    private String codigo;
    private PaqueteTuristico paqueteAsociado;
    private String tipoDescuento;     
    private double valorDescuento;     
    private String fechaInicio;         
    private String fechaFin;          
    private String descripcion;    
    private String estado;

    public Promocion(String codigo, PaqueteTuristico paqueteAsociado, String tipoDescuento, double valorDescuento, String fechaInicio, String fechaFin, String descripcion, String estado) {
        this.codigo = codigo;
        this.paqueteAsociado = paqueteAsociado;
        this.tipoDescuento = tipoDescuento;
        this.valorDescuento = valorDescuento;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public PaqueteTuristico getPaqueteAsociado() {
        return paqueteAsociado;
    }

    public void setPaqueteAsociado(PaqueteTuristico paqueteAsociado) {
        this.paqueteAsociado = paqueteAsociado;
    }

    public String getTipoDescuento() {
        return tipoDescuento;
    }

    public void setTipoDescuento(String tipoDescuento) {
        this.tipoDescuento = tipoDescuento;
    }

    public double getValorDescuento() {
        return valorDescuento;
    }

    public void setValorDescuento(double valorDescuento) {
        this.valorDescuento = valorDescuento;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public double calcularPrecioFinal() {
        double precioOriginal = paqueteAsociado.getPrecioPorPersona();
        double precioFinal = precioOriginal;

        switch (tipoDescuento) {
            case "Porcentaje":
                precioFinal = precioOriginal - (precioOriginal * (valorDescuento / 100.0));
                break;
            case "Monto Fijo":
                precioFinal = precioOriginal - valorDescuento;
                break;
            case "Temporada":
                precioFinal = precioOriginal - (precioOriginal * (valorDescuento / 100.0));
                break;
            default:
                precioFinal = precioOriginal;
        }

        return precioFinal < 0 ? 0 : precioFinal;
    }

    public String dataPromocion() {
        String reporte = "Código: " + codigo + "\n"
            + "Paquete Asociado: " + (paqueteAsociado != null ? paqueteAsociado.getNombre() : "N/A") + "\n"
            + "Tipo Descuento: " + tipoDescuento + "\n"
            + "Valor Descuento: " + valorDescuento + "\n"
            + "Vigencia: " + fechaInicio + " al " + fechaFin + "\n"
            + "Descripción: " + descripcion + "\n"
            + "Estado: " + estado + "\n"
            + "Precio Final Estimado: " + calcularPrecioFinal();
        return reporte;
    }
    
    
}
