package tarea06;

/**
 * Clase que representa un <strong>dron que tiene la capacidad de competir en
 * carreras</strong>.
 * <p>
 * Los objetos de esta clase permiten almacenar y gestionar la información
 * relativa al estado del dron y la información de su aceleración.
 * <p>
 * La clase también posee información general (estática), relativa a los
 * diferentes drones que existen, como:
 * <ul>
 * <li><b>Cantidad total de drones de carreras</b> que existen</li>
 * </ul>
 *
 * @author María José Baños Saldaña
 */
public final class DronCarreras extends DispositivoVolador {

    // ------------------------------------------------------------------------
    // Atributos estáticos públicos (inmutables)
    // Pueden ser accedidos desde fuera de la clase
    // ------------------------------------------------------------------------
    /**
     * Factor de aceleración utlizado para calcular el consumo del dron de
     * carreras.
     * <p>
     * Valor por defecto: {@value}
     */
    public static final double FACTOR_ACELERACION = 1.5;  // Factor de aceleración utilizado para calcular el consumo del dron de carreras

    // ------------------------------------------------------------------------
    // Atributo de objeto inmutable (privado)
    // Representa el estado del objeto pero no puede cambiar su valor
    // ------------------------------------------------------------------------
    private final double aceleracionMaxima;  // Aceleración máxima del dron de carreras

    // ------------------------------------------------------------------------
    // Atributo estático privado (mutable)
    // No depende de instancias de objetos particulares y sólo puede
    // modificarse desde la propia clase
    // ------------------------------------------------------------------------
    private static int numTotalDronesCarreras;

    // =========================
    //     Constructor
    // =========================
    /**
     * Constructor con tres parámetros.
     * <p>
     * Crea un objeto DronCarreras y almacena los datos básicos del dron
     * (<b>modelo</b>,
     * <b>tipo</b> y <b>aceleracionMaxima</b>).
     *
     * @param modelo Modelo del dron: "D-01", "H-02"
     * @param tipoMotor Tipo de motor del dron: "Electrico", "Combustion" o
     * "Hibrido"
     * @param aceleracionMaxima Aceleración máxima que soporta el DronCarreras
     * @throws NullPointerException Si alguno de los parámetros es nulo
     * @throws IllegalArgumentException Si alguno de los parámetros no es válido
     */
    public DronCarreras(String modelo, String tipoMotor, double aceleracionMaxima) throws NullPointerException, IllegalArgumentException {

        // Llamamos al constructor de la clase base
        super(modelo, tipoMotor);

        // Comprobamos si el parámetro aceleracionMaxima es correcto
        if (aceleracionMaxima < 0) {
            throw new IllegalArgumentException("La aceleración máxima no puede ser negativa.");
        }

        // Si todos los parámetros introducidos son correctos, actualizamos los atributos de objeto y de clase
        this.aceleracionMaxima = aceleracionMaxima;
        DronCarreras.numTotalDronesCarreras++;

    }

    // =========================
    //     Getters y Setters
    // =========================
    /**
     * Devuelve la aceleración máxima del dron.
     *
     * @return double aceleración máxima del dron
     */
    public double getAceleracionMaxima() {
        return this.aceleracionMaxima;
    }

    /**
     * Devuelve el número de drones de carreras creados.
     *
     * @return int número de drones de drones de carreras creados
     */
    public static int getNumDronesCarreras() {
        return DronCarreras.numTotalDronesCarreras = 0;
    }

    // =========================
    //      Métodos de acción
    // =========================
    /**
     * Calcula el consumo del dron según la distancia recorrida, el tipo de
     * motor que tiene y su aceleración máxima.
     *
     * @param distanciaRecorrida Dsitancia recorrida por el dispositivo
     * @return double consumo del dron de carreras
     * @throws IllegalArgumentException Si la distancia recorrida es negativa
     * @throws IllegalStateException Si el tipo de motor no coincide con los
     * tipos predefinidos ("Electrico", "Combustion" o "Hibrido")
     */
    @Override
    public double calcularConsumo(int distanciaRecorrida) throws IllegalArgumentException, IllegalStateException {

        double consumo, consumoDronCarreras;

        // Llamamos al método calcularConsumo de la clase padre para calcular el consumo base
        consumo = super.calcularConsumo(distanciaRecorrida);

        // Con los datos obtenidos, calculamos el consumo del dron de carreras
        consumoDronCarreras = consumo + (this.getAceleracionMaxima() * DronCarreras.FACTOR_ACELERACION);

        return consumoDronCarreras;
    }

    // =========================
    // Método Abstracto (sobrescrito)
    // =========================
    /**
     * Realiza el mantenimiento del DronCarreras.
     */
    @Override
    public void realizarMantenimiento() {

        System.out.printf("Realizando mantenimiento del dron con modelo %s: calibración de hélices, aerodinámica, motor...",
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
     * <strong>Y</strong> y la <strong>aceleración máxima</strong> del dron de
     * carreras.
     *
     * @return String del estado actual del objeto
     */
    @Override
    public String toString() {
        return String.format("%s Aceleración máxima: %.2f",
                super.toString(),
                this.getAceleracionMaxima());
    }

}
