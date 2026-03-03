package tarea06;

/**
 * Clase que representa un <strong>dispositivo que tiene la capacidad de
 * volar</strong>.
 * <p>
 * Los objetos de esta clase contienen atributos que permiten almacenar
 * información sobre:</p>
 * <ul>
 * <li><strong>Modelo</strong> del dispositivo volador.</li>
 * <li><strong>Tipo de motor</strong> del dispositivo volador
 * (<strong>Electrico</strong>, <strong>Combustion</strong> o
 * <strong>Hibrido</strong>).</li>
 * <li><strong>Altitud actual</strong> del dispositivo volador (metros).</li>
 * <li><strong>Posición en el eje X</strong>.</li>
 * <li><strong>Posición en el eje Y</strong>.</li>
 * </ul>
 * <p>
 * La clase también dispone de información general (estática), compartida por
 * los dispositivos que existen, como:</p>
 * <ul>
 * <li><strong>Cantidad total de dispositivos</strong> creados.</li>
 * </ul>
 * <p>
 * Estos objetos permiten gestionar tanto el estado actual del dispositivo como
 * las operaciones básicas de desplazamiento y cálculo de consumo.</p>
 *
 * @author María José Baños Saldaña
 */
public abstract class DispositivoVolador implements Desplazable {

    // ------------------------------------------------------------------------
    // Atributos estáticos públicos (inmutables)
    // Pueden ser accedidos desde cualquier caso
    // ------------------------------------------------------------------------
    /**
     * Altitud máxima permitida para los dispositivos voladores (en metros).
     * <p>
     * Altitud máxima por defecto: {@value} metros.
     */
    public static final double ALTITUD_MAXIMA = 50.0;  // Altura máxima en metros

    /**
     * Rango máximo de operación del dispositivo respecto al origen.
     * <p>
     * Rango de operación por defecto: {@value}.
     */
    public static final int RANGO_OPERACION = 100;  // Distancia máxima de cobertura (en puntos de coordenadas)

    /**
     * Modelo por defecto del dispositivo volador.
     * <p>
     * Modelo por defecto: {@value}.
     */
    public static final String MODELO_DEFECTO = "Dispositivo Generico";

    /**
     * Tipo de motor por defecto del dispositivo volador.
     * <p>
     * Tipo de motor por defecto: {@value}.
     */
    public static final String TIPO_MOTOR_DEFECTO = "Electrico";

    // ------------------------------------------------------------------------
    // Atributos estáticos privados (mutables)
    // No dependen de instancias de objetos particulares y sólo pueden 
    // modificarse desde la propia clase
    // ------------------------------------------------------------------------
    private static int numTotalDispositivos = 0; // Número total de dispositivos que existen

    // ------------------------------------------------------------------------
    // Atributos de objeto inmutables (privados)
    // Representan el estado del objeto pero no pueden cambiar su valor
    // ------------------------------------------------------------------------
    private final String modelo;  // Modelo del dispositivo: "D-01", "H-02"
    private final String tipoMotor;  // Tipo de motor del dispositivo: "Electrico", "Combustion" o "Hibrido"

    // ------------------------------------------------------------------------
    // Atributos de objeto variables (privados)
    // Representan el estado del objeto y pueden cambiar su valor
    // ------------------------------------------------------------------------
    protected double altitudActual;  // Altitud a la que se encuentra el dispositivo (en metros)
    protected int posicionX;  // Posición del dispositivo en el eje X
    protected int posicionY;  // Posición del dispositivo en el eje Y

    // =========================
    //     Constructores
    // =========================
    /**
     * Constructor con 2 parámetros. Crea un objeto
     * <code>DispositivoVolador</code> y almacena los datos básicos del
     * dispositivo (<b>modelo</b> y <b>tipoMotor</b>).
     *
     * @param modelo modelo del dispositivo: "D-01", "H-02"
     * @param tipoMotor tipo de motor del dispositivo: "Electrico", "Combustion"
     * o "Hibrido"
     * @throws NullPointerException Si alguno de los parámetros es nulo
     * @throws IllegalArgumentException Si alguno de los parámetros no es válido
     */
    public DispositivoVolador(String modelo, String tipoMotor) throws NullPointerException, IllegalArgumentException {

        // Comprobamos si los parámetros introducidos son correctos
        if (modelo == null) {
            throw new NullPointerException("El modelo del dispositivo no puede ser nulo.");
        }
        if (modelo.equals("")) {
            throw new IllegalArgumentException("El modelo del dispositivo no puede estar vacío.");
        }
        if (tipoMotor == null) {
            throw new NullPointerException("El tipo de motor no puede ser nulo.");
        }
        if (tipoMotor.equals("")) {
            throw new IllegalArgumentException("El tipo de motor no puede estar vacío.");
        }

        // Si el tipo de motor coincide con los valores predeterminados, le asignamos el valor correspondiente
        if (tipoMotor.equals("Electrico") || tipoMotor.equals("Combustion") || tipoMotor.equals("Hibrido")) {
            this.tipoMotor = tipoMotor;
        } else {
            this.tipoMotor = DispositivoVolador.TIPO_MOTOR_DEFECTO;  // Si no coincide le asignamos el valor por defecto
        }

        // Actualizamos todos los atributos
        this.modelo = modelo;
        this.altitudActual = 0.0;
        this.posicionX = 0;
        this.posicionY = 0;
        DispositivoVolador.numTotalDispositivos++;
    }

    /**
     * Constructor sin parámetros. Crea un objeto
     * <code>DispositivoVolador</code> con los parámetros por defecto
     */
    public DispositivoVolador() {
        this(DispositivoVolador.MODELO_DEFECTO, DispositivoVolador.TIPO_MOTOR_DEFECTO);
    }

    // =========================
    //     Getters y Setters
    // =========================
    /**
     * Devuelve el modelo del dispositivo
     *
     * @return String modelo del dispositivo
     */
    public String getModelo() {
        return this.modelo;
    }

    /**
     * Devuelve el tipo de motor del dispositivo
     *
     * @return String tipo de motor del dispositivo
     */
    public String getTipoMotor() {
        return this.tipoMotor;
    }

    /**
     * Devuelve la altitud actual del dispositivo
     *
     * @return double altitud actual del dispositivo
     */
    public double getAltitudActual() {
        return this.altitudActual;
    }

    /**
     * Devuelve la posición en el eje X del dispositivo
     *
     * @return int posición en el ejer X del dispositivo
     */
    public int getPosicionX() {
        return this.posicionX;
    }

    /**
     * Devuelve la posición en el eje Y del dispositivo
     *
     * @return int posición en el ejer Y del dispositivo
     */
    public int getPosicionY() {
        return this.posicionY;
    }

    /**
     * Devuelve el total de dispositivos creados
     *
     * @return int total de dispositivos creados
     */
    public static int getNumDispositivos() {
        return DispositivoVolador.numTotalDispositivos;
    }

    /**
     * Modifica la altitud actual del dispositivo
     *
     * @param altitudActual Altitud actual del dispositivo
     */
    public void setAltitudActual(double altitudActual) {

        if (altitudActual < 0.0 || altitudActual > DispositivoVolador.ALTITUD_MAXIMA) {
            // Si la altitud introducida es negativa o está por encima del límite, le asignamos la altitud inicial
            this.altitudActual = 0.0;
        } else {
            // Si los datos son correctos, le asignamos la altitud introducida
            this.altitudActual = altitudActual;
        }
    }

    /**
     * Modifica la posición en el eje X del dispositivo
     *
     * @param posicionX posición en el eje X del dispositivo
     */
    public void setPosicionX(int posicionX) {

        if (posicionX < -DispositivoVolador.RANGO_OPERACION || posicionX > DispositivoVolador.RANGO_OPERACION) {
            // La posicionX introducida no es correcta, volvemos al origen
            this.posicionX = 0;
        } else {
            // Se asigna la posicionX
            this.posicionX = posicionX;
        }

    }

    /**
     * Modifica la posición en el eje Y del dispositivo
     *
     * @param posicionY posición en el eje Y del dispositivo
     */
    public void setPosicionY(int posicionY) {

        if (posicionY < -DispositivoVolador.RANGO_OPERACION || posicionY > DispositivoVolador.RANGO_OPERACION) {
            // La posicionY introducida no es correcta, volvemos al origen
            this.posicionY = 0;
        } else {
            // Se asigna la posicionY
            this.posicionY = posicionY;
        }

    }

    // =========================
    //      Métodos de acción
    // =========================
    /**
     * Realiza el desplazamiento del dispositivo en los ejes X e Y
     *
     * @param desplazamientoX posiciones que se desplaza en el eje X
     * @param desplazamientoY posiciones que se desplaza en el eje Y
     * @throws IllegalStateException Si el desplazamiento implica salir del
     * rango de operación del dispositivo
     */
    @Override
    public void desplazar(int desplazamientoX, int desplazamientoY) throws IllegalStateException {

        // Comprobamos si el desplazamiento está dentro del rango permitido y lanzamos una excepción si no lo está
        if ((this.getPosicionX() + desplazamientoX) < -DispositivoVolador.RANGO_OPERACION || (this.getPosicionX() + desplazamientoX) > DispositivoVolador.RANGO_OPERACION) {
            throw new IllegalStateException("El dispositivo se ha intentado desplazar fuera de su rango de operación en el eje X.");
        }
        if ((this.getPosicionY() + desplazamientoY) < -DispositivoVolador.RANGO_OPERACION || (this.getPosicionY() + desplazamientoY) > DispositivoVolador.RANGO_OPERACION) {
            throw new IllegalStateException("El dispositivo se ha intentado desplazar fuera de su rango de operación en el eje Y.");
        }

        // Si el desplazamiento está dentro del rango permitido, actualizamos las posiciones en ambos ejes
        this.setPosicionX(this.getPosicionX() + desplazamientoX);
        this.setPosicionY(this.getPosicionY() + desplazamientoY);

    }

    /**
     * Calcula el consumo del dispositivo según la distancia recorrida y el tipo
     * de motor que tiene
     *
     * @param distanciaRecorrida distancia recorrida por el dispositivo
     * @return double consumo del dispositivo
     * @throws IllegalArgumentException Si la distancia recorrida es negativa
     * @throws IllegalStateException Si el tipo de motor del dispositivo es
     * incorrecto
     */
    public double calcularConsumo(int distanciaRecorrida) throws IllegalArgumentException, IllegalStateException {

        double consumo;

        // Si la distancia recorrida es negativa, lanzamos una excepción
        if (distanciaRecorrida < 0) {
            throw new IllegalArgumentException("La distancia recorrida no puede ser negativa.");
        }

        switch (this.getTipoMotor()) {
            case "Electrico":
                consumo = distanciaRecorrida * 1.2;
                break;
            case "Combustion":
                consumo = distanciaRecorrida * 2.0;
                break;
            case "Hibrido":
                consumo = distanciaRecorrida * 1.5;
                break;
            default:
                throw new IllegalStateException("Tipo de motor incorrecto.");
        }

        return consumo;
    }

    // =========================
    // Método Abstracto (sin implementación)
    // =========================
    /**
     * Método abstracto. Realiza el mantenimiento del dispositivo volador.
     * <p>
     * Este método deberá ser implementado por cada subclase para definir las
     * acciones específicas de mantenimiento del tipo de dispositivo.
     */
    public abstract void realizarMantenimiento();

    // =========================
    //      Método toString()
    // =========================
    /**
     * Devuelve el estado actual del dispositivo volador en una cadena de texto
     * formateada.
     * <p>
     * La cadena devuelta incluye el <strong>modelo del dispositivo</strong>, el
     * <strong>tipo de motor</strong>, la <strong>altitud actual</strong> (en
     * metros) y la <strong>posición</strong> en los ejes <strong>X</strong> e
     * <strong>Y</strong>.
     *
     * @return String que representa el estado actual del objeto
     */
    @Override
    public String toString() {
        return String.format(
                "Modelo=%s, Tipo de motor=%s, Altitud=%.2f metros, Posicion en X=%d, Posicion en Y=%d,",
                this.getModelo(),
                this.getTipoMotor(),
                this.getAltitudActual(),
                this.getPosicionX(),
                this.getPosicionY());
    }

}
