/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestiones;

import Clases.PaqueteTuristico;
import Clases.Promocion;

/**
 *
 * @author criscel
 */
public class GestionPromocion {
    private Promocion[] promociones;
    private int cont;
    public static GestionPromocion instancia = new GestionPromocion();

    public GestionPromocion() {
        promociones = new Promocion[100];
        cont = 0;
       PaqueteTuristico paqueteEjemplo = GestionPaquete.instancia.buscarPorCodigo("PQ001");
        if (paqueteEjemplo != null) {
            Promocion promoEjemplo = new Promocion(
                "PR001",
                paqueteEjemplo,
                "Porcentaje",
                15.0,
                "01/08/2026",
                "31/08/2026",
                "Descuento por lanzamiento",
                "Vigente"
            );
            promociones[cont] = promoEjemplo;
            cont++;
        } 
        
        
        
    }

    public boolean registrar(Promocion promo) {
        if (cont >= promociones.length) return false;
        if (buscarPorCodigo(promo.getCodigo()) != null) return false;
        promociones[cont] = promo;
        cont++;
        return true;
    }

    public Promocion buscarPorCodigo(String codigo) {
        for (int i = 0; i < cont; i++) {
            if (promociones[i].getCodigo().equalsIgnoreCase(codigo)) {
                return promociones[i];
            }
        }
        return null;
    }

    public boolean actualizar(String codigoOriginal, Promocion datosNuevos) {
        Promocion promo = buscarPorCodigo(codigoOriginal);
        if (promo != null) {
            promo.setCodigo(datosNuevos.getCodigo());
            promo.setPaqueteAsociado(datosNuevos.getPaqueteAsociado());
            promo.setTipoDescuento(datosNuevos.getTipoDescuento());
            promo.setValorDescuento(datosNuevos.getValorDescuento());
            promo.setFechaInicio(datosNuevos.getFechaInicio());
            promo.setFechaFin(datosNuevos.getFechaFin());
            promo.setDescripcion(datosNuevos.getDescripcion());
            promo.setEstado(datosNuevos.getEstado());
            return true;
        }
        return false;
    }

    public boolean eliminar(String codigo) {
        for (int i = 0; i < cont; i++) {
            if (promociones[i].getCodigo().equalsIgnoreCase(codigo)) {
                for (int j = i; j < cont - 1; j++) {
                    promociones[j] = promociones[j + 1];
                }
                promociones[cont - 1] = null;
                cont--;
                return true;
            }
        }
        return false;
    }

    public String listarPromociones() {
        String reporte = "";
        for (int i = 0; i < cont; i++) {
            reporte += promociones[i].dataPromocion() + "\n";
            reporte += "===============================\n";
        }
        return reporte;
    }

    public Promocion[] getPromociones() {
        return promociones;
    }

    public int getCont() {
        return cont;
    }
}
