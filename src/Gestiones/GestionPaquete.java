/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestiones;

import ClaseDestinoTurístico.DestinoTuristico;
import Clases.PaqueteTuristico;
import Clases.Servicio;

/**
 *
 * @author criscel
 */
public class GestionPaquete {
    private PaqueteTuristico[] paquetes;
    private int cont;

    public static GestionPaquete instancia = new GestionPaquete();

    public GestionPaquete() {
        paquetes = new PaqueteTuristico[100];
        cont = 0;
        PaqueteTuristico paqueteEjemplo = new PaqueteTuristico(
            "PQ001",
            "Cusco Mágico",
            "5 días / 4 noches",
            "Nacional",
            850.0,
            "01/09/2026",
            "05/09/2026",
            20,
            20,
            "Activo");
        DestinoTuristico destinoEjemplo = GestionDestino.instancia.buscarPorNombre("Machu Picchu");
        if (destinoEjemplo != null) {
            paqueteEjemplo.agregarDestino(destinoEjemplo);
        }

        paqueteEjemplo.agregarServicio(new Servicio("Vuelo Lima - Cusco ida y vuelta", "Vuelo"));
        paqueteEjemplo.agregarServicio(new Servicio("Hotel 3 estrellas, 4 noches", "Hotel"));

        paquetes[cont] = paqueteEjemplo;
        cont++;
        
    }

    public boolean registrar(PaqueteTuristico paquete) {
        if (cont >= paquetes.length) return false;
        if (buscarPorCodigo(paquete.getCodigo()) != null) return false;

        paquetes[cont] = paquete;
        cont++;
        return true;
    }

    public PaqueteTuristico buscarPorCodigo(String codigo) {
        for (int i = 0; i < cont; i++) {
            if (paquetes[i].getCodigo().equalsIgnoreCase(codigo)) {
                return paquetes[i];
            }
        }
        return null;
    }

    public boolean actualizar(String codigoOriginal, PaqueteTuristico datosNuevos) {
        PaqueteTuristico paquete = buscarPorCodigo(codigoOriginal);
        if (paquete != null) {
            paquete.setCodigo(datosNuevos.getCodigo());
            paquete.setNombre(datosNuevos.getNombre());
            paquete.setDuracion(datosNuevos.getDuracion());
            paquete.setTipo(datosNuevos.getTipo());
            paquete.setPrecioPorPersona(datosNuevos.getPrecioPorPersona());
            paquete.setFechaSalida(datosNuevos.getFechaSalida());
            paquete.setFechaRetorno(datosNuevos.getFechaRetorno());
            paquete.setCupoMaximo(datosNuevos.getCupoMaximo());
            paquete.setCupoDisponible(datosNuevos.getCupoDisponible());
            paquete.setEstado(datosNuevos.getEstado());
            return true;
        }
        return false;
    }

    public boolean eliminar(String codigo) {
        for (int i = 0; i < cont; i++) {
            if (paquetes[i].getCodigo().equalsIgnoreCase(codigo)) {
                for (int j = i; j < cont - 1; j++) {
                    paquetes[j] = paquetes[j + 1];
                }
                paquetes[cont - 1] = null;
                cont--;
                return true;
            }
        }
        return false;
    }

    public String listarPaquetes() {
        String reporte = "";
        for (int i = 0; i < cont; i++) {
            reporte += paquetes[i].dataPaquete() + "\n";
            reporte += "===============================\n";
        }
        return reporte;
    }

    public PaqueteTuristico[] getPaquetes() {
        return paquetes;
    }

    public int getCont() {
        return cont;
    }
}
