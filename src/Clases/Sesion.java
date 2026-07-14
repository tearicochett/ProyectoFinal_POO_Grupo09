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
public class Sesion {
    private static Empleado empleadoActual;
 
    public static void iniciar(Empleado empleado) {
        empleadoActual = empleado;
    }
 
    public static Empleado getEmpleadoActual() {
        return empleadoActual;
    }
 
    public static void cerrar() {
        empleadoActual = null;
    }
}
