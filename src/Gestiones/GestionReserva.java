/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestiones;

import Clases.Reserva;

/**
 *
 * @author criscel
 */
public class GestionReserva {
    private Reserva[] reservas;
    private int cont;
    public static GestionReserva instancia = new GestionReserva();

    public GestionReserva() {
        reservas = new Reserva[100];
        cont = 0;
    }

    public boolean registrar(Reserva reserva) {
        if (cont >= reservas.length) return false;
        if (buscarPorCodigo(reserva.getCodigoReserva()) != null) return false;

        
        int totalPasajeros = reserva.getCantAdultos() + reserva.getCantMenores();
        if (totalPasajeros > reserva.getPaquete().getCupoDisponible()) return false;

        
        reserva.getPaquete().setCupoDisponible(
            reserva.getPaquete().getCupoDisponible() - totalPasajeros
        );

        reservas[cont] = reserva;
        cont++;
        return true;
    }

    
    public Reserva buscarPorCodigo(String codigo) {
        for (int i = 0; i < cont; i++) {
            if (reservas[i].getCodigoReserva().equalsIgnoreCase(codigo)) {
                return reservas[i];
            }
        }
        return null;
    }

    public boolean eliminar(String codigo) {
        for (int i = 0; i < cont; i++) {
            if (reservas[i].getCodigoReserva().equalsIgnoreCase(codigo)) {
                
                Reserva r = reservas[i];
                int totalPasajeros = r.getCantAdultos() + r.getCantMenores();
                r.getPaquete().setCupoDisponible(r.getPaquete().getCupoDisponible() + totalPasajeros);

                for (int j = i; j < cont - 1; j++) {
                    reservas[j] = reservas[j + 1];
                }
                reservas[cont - 1] = null;
                cont--;
                return true;
            }
        }
        return false;
    }
    
    
    
    

    public Reserva[] getReservas() { return reservas; }
    public int getCont() { return cont; }
}
