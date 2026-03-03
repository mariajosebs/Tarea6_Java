package tarea06;

/**
 * Interfaz que ofrece a un DronReparto la capacidad de cargar y repartir paquetes.
 * @author María José Baños Saldaña
 */

public interface Repartible {
    
    /**
     * Método que permite cargar paquetes en un DronReparto.
     * @param paquetes Número de paquetes a cargar en el dron de reparto
     * @throws IllegalArgumentException Si se excede la capacidad máxima o mínima del dron
     * @throws IllegalStateException Si el estado del dron no es el correcto
     */
    void cargar(int paquetes) throws IllegalArgumentException, IllegalStateException;
    
    /**
     * Método que permite repartir paquetes de un DronReparto.
     * @param paquetes Número de paquetes a repartir en el dron de reparto
     * @throws IllegalArgumentException Si se quieren repartir más o menos paquetes de los disponibles
     * @throws IllegalStateException Si el estado del dron no es el correcto
     */
    void repartir(int paquetes) throws IllegalArgumentException, IllegalStateException;
    
}