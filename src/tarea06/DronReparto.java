package tarea06;

/**
 * Clase que representa un <strong>dron que tiene la capacidad de repartir
 * paquetes</strong>. 
 * <p>
 * Los objetos de esta clase permiten almacenar y gestionar la
 * información relativa al estado del dron y la información de su capacidad.
 * <p>
 * La clase también posee información general (estática), relativa a los
 * diferentes drones que existen, como:
 * <ul>
 * <li><b>Cantidad total de drones de reparto</b> que existen</li>
 * </ul>
 *
 * @author María José Baños Saldaña
 */
public final class DronReparto extends DispositivoVolador implements Repartible {

    // ------------------------------------------------------------------------
    // Atributo de objeto inmutable (privado)
    // Representa el estado del objeto pero no puede cambiar su valor
    // ------------------------------------------------------------------------
    private final int capacidadMaxima;  // Capacidad máxima que puede soportar un dron (en paquetes)

    // ------------------------------------------------------------------------
    // Atributo de objeto variable (privado)
    // Representa el estado del objeto y puede cambiar su valor
    // ------------------------------------------------------------------------
    private int capacidad;  // Capacidad actual del dron (en paquetes)

    // ------------------------------------------------------------------------
    // Atributo estático privado (mutable)
    // No depende de instancias de objetos particulares y sólo puede
    // modificarse desde la propia clase
    // ------------------------------------------------------------------------
    private static int numTotalDronesReparto;  // Número de drones creados hasta el momento

    // =========================
    //     Constructor
    // =========================
    /**
     * Constructor con tres parámetros. 
     * <p>
     * Crea un objeto dron reparto y almacena los datos básicos del dron 
     * (<b>modelo</b>, <b>tipoMotor</b> y <b>capacidadMaxima</b>).
     *
     * @param modelo Modelo del dron: "D-01", "H-02"
     * @param tipoMotor Tipo de motor del dron: "Electrico", "Combustion" o
     * "Hibrido"
     * @param capacidadMaxima Número máximo de paquetes que puede soportar el
     * dron
     * @throws NullPointerException Si alguno de los parámetros es nulo
     * @throws IllegalArgumentException Si alguno de los parámetros no es válido
     */
    public DronReparto(String modelo, String tipoMotor, int capacidadMaxima) throws NullPointerException, IllegalArgumentException {

        // Llamamos al constructor de la superclase (DispositivoVolador)
        super(modelo, tipoMotor);

        // Comprobamos que la capacidad máxima introducida es válida
        if (capacidadMaxima < 0) {
            throw new IllegalArgumentException("La capacidad máxima no puede ser negativa.");
        }

        // Si los valores son correctos, asignamos los valores iniciales de los atributos de objeto
        this.capacidadMaxima = capacidadMaxima;
        this.capacidad = 0;  // Inicializamos el contador de la capacidad actual del dron
        DronReparto.numTotalDronesReparto++;  // Aumentamos el contador de drones de reparto creados

    }

    // =========================
    //     Getters y Setters
    // =========================
    /**
     * Devuelve la capacidad máxima del dron.
     *
     * @return int capacidad máxima del dron.
     */
    public int getCapacidadMaxima() {
        return this.capacidadMaxima;
    }

    /**
     * Devuelve la capacidad actual del dron.
     *
     * @return int capacidad actual del dron
     */
    public int getCapacidad() {
        return this.capacidad;
    }

    /**
     * Devuelve el número total de drones de reparto creados hasta el momento.
     *
     * @return int número total de drones de reparto creados
     */
    public static int getNumDronesReparto() {
        return DronReparto.numTotalDronesReparto = 0;
    }

    /**
     * Establece la capacidad actual del dron.
     *
     * @param capacidad capacidad actual del dron
     */
    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    // =========================
    //      Métodos de acción
    // =========================
    /**
     * Realiza el desplazamiento del dron de reparto en los ejes X e Y.
     *
     * @param desplazamientoX Posiciones que se desplaza en el eje X
     * @param desplazamientoY Posiciones que se desplaza en el eje Y
     * @throws IllegalStateException Si el dron intenta iniciar un
     * desplazamiento sin llevar carga
     * @throws IllegalStateException Si el desplazamiento implica salir del rango de operación del dispositivo
     */
    @Override
    public void desplazar(int desplazamientoX, int desplazamientoY) throws IllegalStateException {

        // Comprobamos si se está intentando realizar un desplazamiento sin carga
        if (this.getCapacidad() <= 0) {
            throw new IllegalStateException("El dron de reparto no se puede desplazar ya que no tiene carga.");

        }

        // Si el dron lleva carga, iniciamos el desplazamiento llamando al método de la clase padre
        super.desplazar(desplazamientoX, desplazamientoY);

    }

    /**
     * Método que permite cargar paquetes en un dron de reparto.
     *
     * @param paquetes Número de paquetes a cargar en el dron de reparto
     * @throws IllegalArgumentException Si el número de paquetes a cargar es
     * menor que 1
     * @throws IllegalStateException Si el número de paquetes a cargar se excede
     * de la capacidad máxima del dron
     */
    @Override
    public void cargar(int paquetes) throws IllegalArgumentException, IllegalStateException {

        int nuevaCapacidad;

        if (paquetes < 1) {
            throw new IllegalArgumentException("No se puede cargar: El mínimo de paquetes a cargar es 1.");
        }

        nuevaCapacidad = this.getCapacidad() + paquetes;  // Nueva capacidad de dron al sumarle los paquetes cargados en el método

        if (nuevaCapacidad > this.getCapacidadMaxima()) {
            throw new IllegalStateException("No se puede cargar: Se excede la capacidad máxima del dron.");
        }

        // Si el parámetro introducido es correcto, actualizamos la capacidad actual del dron
        this.setCapacidad(nuevaCapacidad);

    }

    /**
     * Método que permite repartir paquetes de un dron de reparto.
     *
     * @param paquetes Número de paquetes a repartir
     * @throws IllegalArgumentException Si se quiere repartir menos de un
     * paquete
     * @throws IllegalStateException Si se quieren repartir más paquetes de los
     * que hay disponibles
     */
    @Override
    public void repartir(int paquetes) throws IllegalArgumentException, IllegalStateException {

        int difCapacidad;

        if (paquetes < 1) {
            throw new IllegalArgumentException("No se puede repartir: El mínimo de paquetes a repartir es 1.");
        }
        if (paquetes > this.getCapacidad()) {
            throw new IllegalStateException("No se puede repartir: Se quieren repartir más paquetes de los disponibles.");
        }

        difCapacidad = this.getCapacidad() - paquetes;  // Diferencia de capacidad entre la capacidad actual del dron y el número de paquetes repartidos

        // Establecemos la capacidad actual, una vez repartidos los paquetes
        this.setCapacidad(difCapacidad);

    }

    // =========================
    // Método Abstracto (sobrescrito)
    // =========================
    /**
     * Realiza el mantenimiento del DronReparto.
     */
    @Override
    public void realizarMantenimiento() {
        System.out.printf("Realizando mantenimiento del dron con modelo %s: revisión de garras, compartimiento, estabilidad...",
                this.getModelo());
    }

    // =========================
    //      Método toString()
    // =========================
    /**
     * Devuelve el estado actual del dispositivo volador en una cadena de texto
     * formateada.
     * <p>
     * La cadena devuelta incluye el <strong>modelo del dispositivo</strong>, el
     * <strong>tipo de motor</strong>, la <strong>altitud actual</strong> (en
     * metros), la <strong>posición</strong> en los ejes <strong>X</strong> e
     * <strong>Y</strong> y la <strong>capacidad actual</strong> del dron de
     * reparto.
     * @return String del estado actual del objeto
     */
    @Override
    public String toString() {

        return String.format("%s Capacidad: %d",
                super.toString(), // Llamos al método padre para reutilizar el código previamente escrito
                this.getCapacidad());  // Añadimos la capacidad
    }

}
