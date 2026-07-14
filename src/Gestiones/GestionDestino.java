/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestiones;

import ClaseDestinoTurístico.DestinoTuristico;

/**
 *
 * @author criscel
 */
public class GestionDestino {
    private DestinoTuristico[] destinos;
    private int cont;

    public static GestionDestino instancia = new GestionDestino();

    public GestionDestino() {
        destinos = new DestinoTuristico[100];
        destinos[0] = new DestinoTuristico("Machu Picchu", "Perú", "Cusco",
            "Ciudadela inca ubicada en lo alto de los Andes, Patrimonio de la Humanidad",
            "Templado - lluvioso en verano", "Español", obtenerRutaImagen("/imagenes/machuPicchu.jpe"));
        destinos[1] = new DestinoTuristico("Cancún", "México", "Cancún",
            "Destino de playa en el Caribe mexicano, famoso por sus aguas turquesa",
            "Tropical - cálido y húmedo", "Español", obtenerRutaImagen("/imagenes/cancun.jpe"));
        destinos[2] = new DestinoTuristico("París", "Francia", "París",
            "Ciudad conocida como la ciudad del amor, hogar de la Torre Eiffel",
            "Templado oceánico", "Francés", obtenerRutaImagen("/imagenes/paris.jpe"));
        cont = 3;
    }
    
    private String obtenerRutaImagen(String recurso) {
    java.net.URL url = getClass().getResource(recurso);
    if (url != null) {
        return url.getPath();
    }
    return "";
}
    
    public boolean registrar(DestinoTuristico destino) {
        if (cont >= destinos.length) return false;
        if (buscarPorNombre(destino.getNombre()) != null) return false;
        destinos[cont] = destino;
        cont++;
        return true;
    }
    
    public DestinoTuristico buscarPorNombre(String nombre) {
        for (int i = 0; i < cont; i++) {
            if (destinos[i].getNombre().equalsIgnoreCase(nombre)) {
                return destinos[i];
            }
        }
        return null;
    }
    
     public boolean actualizar(String nombreOriginal, DestinoTuristico datosNuevos) {
        DestinoTuristico destino = buscarPorNombre(nombreOriginal);
        if (destino != null) {
            destino.setNombre(datosNuevos.getNombre());
            destino.setPais(datosNuevos.getPais());
            destino.setCiudad(datosNuevos.getCiudad());
            destino.setDescripcion(datosNuevos.getDescripcion());
            destino.setClima(datosNuevos.getClima());
            destino.setIdiomaPrincipal(datosNuevos.getIdiomaPrincipal());
            destino.setRutaImagen(datosNuevos.getRutaImagen());
            return true;
        }
        return false;
    }
    public boolean eliminar(String nombre) {
        for (int i = 0; i < cont; i++) {
            if (destinos[i].getNombre().equalsIgnoreCase(nombre)) {
                for (int j = i; j < cont - 1; j++) {
                    destinos[j] = destinos[j + 1];
                }
                destinos[cont - 1] = null;
                cont--;
                return true;
            }
        }
        return false;
    }
    
    public DestinoTuristico[] getDestinos() { 
        return destinos; 
    }
    public int getCont() { 
        return cont; 
    }
    
}
