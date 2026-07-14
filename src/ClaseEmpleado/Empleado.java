/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ClaseEmpleado;

/**
 *
 * @author USUARIO
 */
public abstract class Empleado {
    protected String dni;
    protected String nombre;
    protected String apellido;
    protected String usuario;
    protected String contraseña;
    protected String rol;

    public Empleado(String dni, String nombre, String apellido, String usuario, String contraseña, String rol) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.usuario = usuario;
        this.contraseña = contraseña;
        this.rol = rol;
    }
    
    public abstract String obtenerPermisos();
    
    public String dataEmpleado(){
        return "--Empleado ordinario--"+"\n"+
                "Nombre completo(DNI): "+nombre+" "+apellido+"["+dni+"]"+"\n"+
                "Usuario: "+usuario+"\n"+
                "Contraseña: "+contraseña+"\n"+
                "Rol: "+rol;
              
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
    
    
    
}
