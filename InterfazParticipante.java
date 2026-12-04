package JavaApplication23;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 * Ventana principal: formulario para capturar y presentar los datos
 * de un participante.
 */
public class InterfazParticipante extends JFrame {

    // Objeto que guarda y presenta los datos
    private final ProcesarDatos procesador = new ProcesarDatos();

    // Componentes del formulario
    private JTextField txtMatricula;
    private JTextField txtNombres;
    private JTextField txtApellidos;
    private JTextField txtCuatrimestre;
    private JButton btnCapturar;
    private JButton btnPresentar;

    public InterfazParticipante() {
        initComponentes();
    }

    /** Crea y acomoda los componentes de la ventana. */
    private void initComponentes() {
        setTitle("Datos del Participante");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());

        txtMatricula = new JTextField(20);
        txtNombres = new JTextField(20);
        txtApellidos = new JTextField(20);
        txtCuatrimestre = new JTextField(20);

        btnCapturar = new JButton("Capturar");
        btnPresentar = new JButton("Presentar");

        // Etiquetas y campos, uno debajo del otro
        agregarFila("Matrícula:", txtMatricula, 0);
        agregarFila("Nombres:", txtNombres, 1);
        agregarFila("Apellidos:", txtApellidos, 2);
        agregarFila("Cuatrimestre:", txtCuatrimestre, 3);

        // Botones en la última fila
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 10, 10, 10);
        gbc.gridy = 4;
        gbc.gridx = 0;
        add(btnCapturar, gbc);
        gbc.gridx = 1;
        add(btnPresentar, gbc);

        // Acciones de los botones
        btnCapturar.addActionListener(e -> capturar());
        btnPresentar.addActionListener(e -> presentar());

        pack();
        setLocationRelativeTo(null); // centrar en pantalla
    }

    /** Agrega una etiqueta con su campo de texto en la fila indicada. */
    private void agregarFila(String texto, JTextField campo, int fila) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 0, 10);
        gbc.gridy = fila;

        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        add(new JLabel(texto), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        add(campo, gbc);
    }

    /** Botón "Capturar": valida los campos y se los pasa a ProcesarDatos. */
    private void capturar() {
        String matricula = txtMatricula.getText().trim();
        String nombres = txtNombres.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String textoCuatri = txtCuatrimestre.getText().trim();

        // Que no haya campos vacíos
        if (matricula.isEmpty() || nombres.isEmpty()
                || apellidos.isEmpty() || textoCuatri.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debes llenar todos los campos.",
                    "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // El cuatrimestre debe ser un número
        int cuatrimestre;
        try {
            cuatrimestre = Integer.parseInt(textoCuatri);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El cuatrimestre debe ser un número.",
                    "Dato inválido", JOptionPane.ERROR_MESSAGE);
            return;
        }

        procesador.capturarDatos(matricula, nombres, apellidos, cuatrimestre);
        JOptionPane.showMessageDialog(this, "Datos capturados correctamente.");
    }
    /** Botón "Presentar": muestra lo que guardó ProcesarDatos. */
void presentar() {
        JOptionPane.showMessageDialog(this, procesador.presentarDatos(),
                "Datos del participante", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new InterfazParticipante().setVisible(true));
    }
} 