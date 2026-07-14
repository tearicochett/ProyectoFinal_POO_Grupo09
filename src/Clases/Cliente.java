/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author criscel
 */
public class Cliente {
    private String dniPasaporte;
    private String nombres;
    private String apellidos;
    private String fechaNacimiento;
    private String nacionalidad;
    private String telefono;
    private String correo;

    public Cliente(String dniPasaporte, String nombres, String apellidos, String fechaNacimiento, String nacionalidad, String telefono, String correo) {
        this.dniPasaporte = dniPasaporte;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.fechaNacimiento = fechaNacimiento;
        this.nacionalidad = nacionalidad;
        this.telefono = telefono;
        this.correo = correo;
    }

    public String getDniPasaporte() {
        return dniPasaporte;
    }

    public void setDniPasaporte(String dniPasaporte) {
        this.dniPasaporte = dniPasaporte;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    public String dataCliente() {
        return "DNI/Pasaporte: " + dniPasaporte + "\n"
            + "Nombre: " + getNombreCompleto() + "\n"
            + "Fecha Nacimiento: " + fechaNacimiento + "\n"
            + "Nacionalidad: " + nacionalidad + "\n"
            + "Teléfono: " + telefono + "\n"
            + "Correo: " + correo;
    }

    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }
    
}
