/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ClaseEmpleado;

/**
 *
 * @author USUARIO
 */
public class Operadores extends Empleado{

    public Operadores(String dni, String nombre, String apellido, String usuario, String contraseña, String rol) {
        super(dni, nombre, apellido, usuario, contraseña, "Operador");
    }

    @Override
    public String obtenerPermisos() {
        return "Acceso Operativo: Control y modificación de Itinerarios detallados y verificación de Cupos.";
    }
    
    @Override
    public String dataEmpleado() {
        return "--Empleado Operador--"+"\n"+
                "Nombre completo(DNI): "+nombre+" "+apellido+"["+dni+"]"+"\n"+
                "Usuario: "+usuario+"\n"+
                "Contraseña: "+contraseña+"\n"+
                "Rol: "+rol;
    }

    
    
}
