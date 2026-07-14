/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ClaseEmpleado;

/**
 *
 * @author USUARIO
 */
public class Asesores extends Empleado {
    private int cantidadVentasRealizadas;

    public Asesores(String dni, String nombre, String apellido, String usuario, String contraseña, String rol) {
        super(dni, nombre, apellido, usuario, contraseña, "Asesor de Viaje");
        this.cantidadVentasRealizadas = 0;
    }

    @Override
    public String obtenerPermisos() {
        return "Acceso Comercial: Gestión de Clientes, Creación de Reservas y Registro de Pagos.";
    }

    public int getCantidadVentasRealizadas() { return cantidadVentasRealizadas; }
    public void incrementarVentas() { this.cantidadVentasRealizadas++; }

    @Override
    public String dataEmpleado() {
        return "--Empleado Asesor de ventas--"+"\n"+
                "Nombre completo(DNI): "+nombre+" "+apellido+"["+dni+"]"+"\n"+
                "Usuario: "+usuario+"\n"+
                "Contraseña: "+contraseña+"\n"+
                "Rol: "+rol;
    }
}
    

