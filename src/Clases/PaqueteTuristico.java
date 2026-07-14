/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import ClaseDestinoTurístico.DestinoTuristico;

/**
 *
 * @author criscel
 */
public class PaqueteTuristico {
    private String codigo;
    private String nombre;
    private DestinoTuristico[] destinosIncluidos;
    private int contadorDestinos;    
    
    private Servicio[] serviciosIncluidos;
    private int contadorServicios;
    
    private DiaItinerario[] itinerario;
    private int contadorItinerario;
    
    private String duracion;                      
    private String tipo;                          
    private double precioPorPersona;
    private String fechaSalida;                   
    private String fechaRetorno;
    private int cupoMaximo;
    private int cupoDisponible;                   
    private String estado;

    public PaqueteTuristico(String codigo, String nombre, String duracion, String tipo, double precioPorPersona, String fechaSalida, String fechaRetorno, int cupoMaximo, int cupoDisponible, String estado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.duracion = duracion;
        this.tipo = tipo;
        this.precioPorPersona = precioPorPersona;
        this.fechaSalida = fechaSalida;
        this.fechaRetorno = fechaRetorno;
        this.cupoMaximo = cupoMaximo;
        this.cupoDisponible = cupoDisponible;
        this.estado = estado;
        
        this.destinosIncluidos = new DestinoTuristico[15];
        this.contadorDestinos = 0;   
        
        this.serviciosIncluidos = new Servicio[10];
        this.contadorServicios = 0;
        
        this.itinerario = new DiaItinerario[15];
        this.contadorItinerario = 0;
        
    }
    
    public boolean agregarDestino(DestinoTuristico destino) {
        if (contadorDestinos < destinosIncluidos.length) {
            this.destinosIncluidos[contadorDestinos] = destino;
            contadorDestinos++;
            return true;
        } else {
            System.out.println("No se pueden agregar más destinos.");
            return false;
        }
    }
    
    public boolean quitarDestino(int indice) {
        if (indice < 0 || indice >= contadorDestinos) return false;
        for (int j = indice; j < contadorDestinos - 1; j++) {
            destinosIncluidos[j] = destinosIncluidos[j + 1];
        }
        destinosIncluidos[contadorDestinos - 1] = null;
        contadorDestinos--;
        return true;
    }

    public DestinoTuristico[] getDestinosIncluidos() {
        return destinosIncluidos;
    }
    
    public int getContadorDestinos() {
        return contadorDestinos;
    }

    public boolean agregarServicio(Servicio servicio) {
        if (contadorServicios < serviciosIncluidos.length) {
            this.serviciosIncluidos[contadorServicios] = servicio;
            contadorServicios++;
            return true;
        } else {
            System.out.println("No se pueden agregar más servicios.");
            return false;
        }
    }
    public boolean quitarServicio(int indice) {
        if (indice < 0 || indice >= contadorServicios) return false;
        for (int j = indice; j < contadorServicios - 1; j++) {
            serviciosIncluidos[j] = serviciosIncluidos[j + 1];
        }
        serviciosIncluidos[contadorServicios - 1] = null;
        contadorServicios--;
        return true;
    }
    
    public boolean agregarDiaItinerario(DiaItinerario dia) {
    if (contadorItinerario < itinerario.length) {
        this.itinerario[contadorItinerario] = dia;
        contadorItinerario++;
        return true;
    }
    return false;
}

    public boolean quitarDiaItinerario(int indice) {
        if (indice < 0 || indice >= contadorItinerario) return false;
        for (int j = indice; j < contadorItinerario - 1; j++) {
            itinerario[j] = itinerario[j + 1];
        }
        itinerario[contadorItinerario - 1] = null;
        contadorItinerario--;
        return true;
    }

    public DiaItinerario[] getItinerario() { return itinerario; }
    public int getContadorItinerario() { return contadorItinerario; }
    
    

    public Servicio[] getServiciosIncluidos() {
        return serviciosIncluidos;
    }
    
    public int getContadorServicios() {
        return contadorServicios;
    }
    
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDuracion() { return duracion; }
    public void setDuracion(String duracion) { this.duracion = duracion; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public double getPrecioPorPersona() { return precioPorPersona; }
    public void setPrecioPorPersona(double precioPorPersona) { this.precioPorPersona = precioPorPersona; }

    public String getFechaSalida() { return fechaSalida; }
    public void setFechaSalida(String fechaSalida) { this.fechaSalida = fechaSalida; }

    public String getFechaRetorno() { return fechaRetorno; }
    public void setFechaRetorno(String fechaRetorno) { this.fechaRetorno = fechaRetorno; }

    public int getCupoMaximo() { return cupoMaximo; }
    public void setCupoMaximo(int cupoMaximo) { this.cupoMaximo = cupoMaximo; }

    public int getCupoDisponible() { return cupoDisponible; }
    public void setCupoDisponible(int cupoDisponible) { this.cupoDisponible = cupoDisponible; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
    
    
    
    
    public String dataPaquete() {
        String reporte = "Código: " + codigo + "\n"
            + "Nombre: " + nombre + "\n"
            + "Duración: " + duracion + "\n"
            + "Tipo: " + tipo + "\n"
            + "Precio x Persona: " + precioPorPersona + "\n"
            + "Fecha Salida: " + fechaSalida + "\n"
            + "Fecha Retorno: " + fechaRetorno + "\n"
            + "Cupo Máximo: " + cupoMaximo + "\n"
            + "Cupo Disponible: " + cupoDisponible + "\n"
            + "Estado: " + estado + "\n"
            + "Destinos incluidos: ";
        for (int i = 0; i < contadorDestinos; i++) {
            reporte += destinosIncluidos[i].getNombre() + (i < contadorDestinos - 1 ? ", " : "");
        }
        reporte += "\nServicios incluidos: ";
        for (int i = 0; i < contadorServicios; i++) {
            reporte += serviciosIncluidos[i].getDescripcion() + " (" + serviciosIncluidos[i].getTipoServicio() + ")"
                + (i < contadorServicios - 1 ? ", " : "");
        }
        return reporte;
    }
}

