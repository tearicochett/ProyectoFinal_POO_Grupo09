/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestiones;

import Clases.Cliente;

/**
 *
 * @author criscel
 */
public class GestionCliente {
    private Cliente[] clientes;
    private int cont;
    public static GestionCliente instancia = new GestionCliente();

    public GestionCliente() {
        clientes = new Cliente[100];
        cont = 0;

        clientes[0] = new Cliente("70123456", "Juan", "Pérez López",
        "15/03/1990", "Peruana", "987654321", "juan.perez@email.com");

        clientes[1] = new Cliente("72345678", "María", "González Ramos",
            "22/07/1985", "Peruana", "976543210", "maria.gonzalez@email.com");

        clientes[2] = new Cliente("A1234567", "Carlos", "Martínez Soto",
            "10/11/1992", "Mexicana", "5512345678", "carlos.martinez@email.com");

        clientes[3] = new Cliente("68912345", "Lucía", "Fernández Vega",
            "05/01/1988", "Peruana", "965432109", "lucia.fernandez@email.com");

        clientes[4] = new Cliente("B9988776", "Andrés", "Rodríguez Paz",
            "18/09/1995", "Colombiana", "3101234567", "andres.rodriguez@email.com");

        clientes[5] = new Cliente("75643210", "Valentina", "Torres Díaz",
            "30/04/1993", "Peruana", "954321098", "valentina.torres@email.com");

        clientes[6] = new Cliente("C5544332", "Roberto", "Silva Castro",
            "12/12/1980", "Chilena", "912345678", "roberto.silva@email.com");

        clientes[7] = new Cliente("71234567", "Camila", "Vargas Ruiz",
            "25/06/1997", "Peruana", "943210987", "camila.vargas@email.com");

        clientes[8] = new Cliente("D3322110", "Fernando", "López Herrera",
            "08/02/1991", "Argentina", "1123456789", "fernando.lopez@email.com");

        clientes[9] = new Cliente("73456789", "Isabella", "Chávez Mendoza",
            "17/10/1989", "Peruana", "932109876", "isabella.chavez@email.com");
        cont = 10;
    }

    public boolean registrar(Cliente cliente) {
        if (cont >= clientes.length) return false;
        if (buscarPorDni(cliente.getDniPasaporte()) != null) return false;
        clientes[cont] = cliente;
        cont++;
        return true;
    }

    public Cliente buscarPorDni(String dni) {
        for (int i = 0; i < cont; i++) {
            if (clientes[i].getDniPasaporte().equalsIgnoreCase(dni)) {
                return clientes[i];
            }
        }
        return null;
    }

    public boolean actualizar(String dniOriginal, Cliente datosNuevos) {
        Cliente cliente = buscarPorDni(dniOriginal);
        if (cliente != null) {
            cliente.setDniPasaporte(datosNuevos.getDniPasaporte());
            cliente.setNombres(datosNuevos.getNombres());
            cliente.setApellidos(datosNuevos.getApellidos());
            cliente.setFechaNacimiento(datosNuevos.getFechaNacimiento());
            cliente.setNacionalidad(datosNuevos.getNacionalidad());
            cliente.setTelefono(datosNuevos.getTelefono());
            cliente.setCorreo(datosNuevos.getCorreo());
            return true;
        }
        return false;
    }

    public boolean eliminar(String dni) {
        for (int i = 0; i < cont; i++) {
            if (clientes[i].getDniPasaporte().equalsIgnoreCase(dni)) {
                for (int j = i; j < cont - 1; j++) {
                    clientes[j] = clientes[j + 1];
                }
                clientes[cont - 1] = null;
                cont--;
                return true;
            }
        }
        return false;
    }

    public Cliente[] getClientes() { return clientes; }
    public int getCont() { return cont; }
}
