/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author criscel
 */
public class DiaItinerario {
    private int numeroDia;
    private String descripcionActividades;
 
    public DiaItinerario(int numeroDia, String descripcionActividades) {
        this.numeroDia = numeroDia;
        this.descripcionActividades = descripcionActividades;
    }
 
    public int getNumeroDia() { return numeroDia; }
    public void setNumeroDia(int numeroDia) { this.numeroDia = numeroDia; }
 
    public String getDescripcionActividades() { return descripcionActividades; }
    public void setDescripcionActividades(String descripcionActividades) { this.descripcionActividades = descripcionActividades; }
}
