/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ClaseEmpleado;

/**
 *
 * @author USUARIO
 */
public class Administrador extends Empleado{

    public Administrador(String dni, String nombre, String apellido, String usuario, String contraseña, String rol) {
        super(dni, nombre, apellido, usuario, contraseña, "Administrador");
    }

    @Override
    public String obtenerPermisos() {
        return "Acceso Total: Gestión de Empleados, Destinos, Paquetes y Promociones.";
    }

    @Override
    public String dataEmpleado() {
        return "--Empleado Administrador--"+"\n"+
                "Nombre completo(DNI): "+nombre+" "+apellido+"["+dni+"]"+"\n"+
                "Usuario: "+usuario+"\n"+
                "Contraseña: "+contraseña+"\n"+
                "Rol: "+rol;
    }
    
    
    
}
