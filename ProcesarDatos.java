package JavaApplication23;

/**
 * Clase encargada de guardar y presentar los datos de un participante.
 * La interfaz gráfica no toca los datos directamente: le pide todo a esta clase.
 */
public class ProcesarDatos {

    // Atributos privados (encapsulamiento)
    private String matricula;
    private String nombres;
    private String apellidos;
    private int cuatrimestre;
    private boolean hayDatos; // indica si ya se capturó algo

    /**
     * Recibe los datos desde la GUI y los almacena.
     */
    public void capturarDatos(String matricula, String nombres, String apellidos, int cuatrimestre) {
        this.matricula = matricula;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cuatrimestre = cuatrimestre;
        this.hayDatos = true;
    }

    /**
     * Devuelve los datos guardados en un texto listo para mostrar.
     */
    public String presentarDatos() {
        if (!hayDatos) {
            return "Todavía no se han capturado datos.";
        }
        return "Matrícula: " + matricula + "\n"
             + "Nombres: " + nombres + "\n"
             + "Apellidos: " + apellidos + "\n"
             + "Cuatrimestre: " + cuatrimestre;
    }
} 