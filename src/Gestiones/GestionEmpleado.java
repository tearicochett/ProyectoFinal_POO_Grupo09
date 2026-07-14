/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestiones;

import ClaseEmpleado.Administrador;
import ClaseEmpleado.Asesores;
import ClaseEmpleado.Empleado;
import ClaseEmpleado.Operadores;

/**
 *
 * @author USUARIO
 */
public class GestionEmpleado {
    private Empleado[] empleados;
    private int cont;
    
    public static GestionEmpleado instancia = new GestionEmpleado();
    
    public GestionEmpleado() {
        empleados = new Empleado[100];
        this.empleados[0] = new Administrador("43558709", "Tadeo Miguel", "Álvarez Montes", "admin1", "000000", "Administrador");
        this.empleados[1] = new Asesores("72149563", "Carlos", "Mendoza Hernández", "asesor1", "111111", "Asesor");
        this.empleados[2] = new Operadores("10482637", "María Fernanda", "López Quispe", "operador1", "222222", "Operador");
        this.cont = 3;
    }
    
    
    public Empleado validarLogin(String usuario, String clave){
        for (int i = 0; i < cont; i++) {
             if(empleados[i].getUsuario().equals(usuario) && empleados[i].getContraseña().equals(clave)){
                 return empleados[i];
             }
        }
        return null;
    }
    
    public boolean ingresarEmpleados(String dni, String nombre, String apellido, String usuario, String contraseña, String rol){
        if (cont >= empleados.length) return false;
        
        switch (rol) {
            case "Administrador":
                empleados[cont] = new Administrador(dni, nombre, apellido, usuario, contraseña, rol);
                break;
            case "Asesor":
            case "Asesor de Viaje":
                empleados[cont] = new Asesores(dni, nombre, apellido, usuario, contraseña, rol);
                break;
            case "Operador":
                empleados[cont] = new Operadores(dni, nombre, apellido, usuario, contraseña, rol);
                break;
            default:
                return false;
        }
        cont++;
        return true;
    }
    
    public Empleado buscarEmpleado(String dni) {
        for (int i = 0; i < cont; i++) {
            if (empleados[i].getDni().equals(dni)) {
                return empleados[i];
            }
        }
        return null;
    }
    
    public boolean modificarEmpleado(String dni, String nombre, String apellido, String usuario, String contraseña, String rol) {
        Empleado emp = buscarEmpleado(dni);
        if (emp != null) {
            emp.setNombre(nombre);
            emp.setApellido(apellido);
            emp.setUsuario(usuario);
            emp.setContraseña(contraseña);
            emp.setRol(rol);
            return true; 
        }
        return false; 
    }
    
    
    public boolean eliminarEmpleado(String dni) {
        for (int i = 0; i < cont; i++) {
            if (empleados[i].getDni().equals(dni)) {
                for (int j = i; j < cont - 1; j++) {
                    empleados[j] = empleados[j + 1];
                }
                empleados[cont - 1] = null; 
                cont--;
                return true;
            }
        }
        return false;
    }
    
    
    
    public String listarEmpleados(){
        String reporte="";
        for (int i = 0; i < cont; i++) {
            reporte += empleados[i].dataEmpleado()+"\n";
            reporte += "===============================\n";
        }
        return reporte;
    }

    public int getCont() {
        return cont;
    }

    public void setCont(int cont) {
        this.cont = cont;
    }
    
    public Empleado[] getEmpleados() {
        return empleados;
    }
   
    
    
    
    
    
}
