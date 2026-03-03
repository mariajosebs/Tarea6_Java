package tarea06;

/**
 * Interfaz que ofrece a un DispositivoVolador la capacidad de desplazarse.
 * @author María José Baños Saldaña
 */

public interface Desplazable {

    /**
     * Realiza el desplazamiento del DispositivoVolador en los ejes X e Y.
     * @param desplazamientoX Posiciones que se mueve el dispositivo en el eje X
     * @param desplazamientoY Posiciones que se mueve el dispositivo en el eje Y
     * @throws IllegalStateException Si el desplazamiento implica salir del rango
     * de operación del dispositivo 
     */
    void desplazar(int desplazamientoX, int desplazamientoY) throws IllegalStateException;
    
}
