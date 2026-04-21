package vista;

import entidades.Cliente;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;

public class ControladorCuestionario {

    @FXML private Label lblPregunta;
    @FXML private RadioButton rbA;
    @FXML private RadioButton rbB;
    @FXML private RadioButton rbC;
    @FXML private RadioButton rbD;
    @FXML private Label lblResultado;
    @FXML private ToggleGroup grupo1;

    private Cliente cliente;

    // Este método se ejecuta al cargar la ventana
    @FXML
    public void initialize() {
        try {
            cliente = new Cliente();
        } catch (Exception e) {
            mostrarError("No se pudo inicializar el cliente UDP");
            e.printStackTrace();
        }
    }

    @FXML
    private void iniciarCuestionario() {
        try {
            // Enviar mensaje al servidor para iniciar el cuestionario
            String respuesta = cliente.enviar("INICIAR");

            // Si llega una pregunta, mostrarla
            if (respuesta.startsWith("PREGUNTA")) {
                mostrarPregunta(respuesta);
                lblResultado.setText("Resultado final:");
                grupo1.selectToggle(null);
            } else {
                mostrarError("No se pudo iniciar el cuestionario");
            }

        } catch (Exception e) {
            mostrarError("Error al comunicarse con el servidor");
            e.printStackTrace();
        }
    }

    @FXML
    private void siguientePregunta() {
        try {
            String opcionSeleccionada = obtenerRespuestaSeleccionada();

            // Si no selecciona ninguna opción, mostrar mensaje
            if (opcionSeleccionada.isEmpty()) {
                mostrarError("Seleccione una respuesta antes de continuar");
                return;
            }

            // Enviar la respuesta seleccionada al servidor
            String respuesta = cliente.enviar(opcionSeleccionada);

            // Si el servidor manda otra pregunta, mostrarla
            if (respuesta.startsWith("PREGUNTA")) {
                mostrarPregunta(respuesta);
            }
            // Si ya terminó, mostrar resultado final
            else if (respuesta.startsWith("FINAL")) {
                mostrarResultadoFinal(respuesta);
            }
            // Si llega error, mostrarlo
            else if (respuesta.startsWith("ERROR")) {
                mostrarError(respuesta);
            }

            // Limpiar selección para la siguiente pregunta
            grupo1.selectToggle(null);

        } catch (Exception e) {
            mostrarError("Error al comunicarse con el servidor");
            e.printStackTrace();
        }
    }

    // Método para mostrar la pregunta y sus opciones
    private void mostrarPregunta(String respuestaServidor) {
        String[] partes = respuestaServidor.split("\\|");

        // partes[0] = PREGUNTA
        // partes[1] = enunciado
        // partes[2] = opción A
        // partes[3] = opción B
        // partes[4] = opción C
        // partes[5] = opción D

        lblPregunta.setText(partes[1]);
        rbA.setText("A) " + partes[2]);
        rbB.setText("B) " + partes[3]);
        rbC.setText("C) " + partes[4]);
        rbD.setText("D) " + partes[5]);
    }

    // Método para saber qué opción eligió el usuario
    private String obtenerRespuestaSeleccionada() {
        if (rbA.isSelected()) return "A";
        if (rbB.isSelected()) return "B";
        if (rbC.isSelected()) return "C";
        if (rbD.isSelected()) return "D";
        return "";
    }

    // Método para mostrar el resultado final del cuestionario
    private void mostrarResultadoFinal(String respuestaServidor) {
        String[] partes = respuestaServidor.split("\\|");

        // partes[0] = FINAL
        // partes[1] = correctas
        // partes[2] = incorrectas

        lblResultado.setText("Resultado final: Correctas: " + partes[1] + " | Incorrectas: " + partes[2]);
        lblPregunta.setText("Cuestionario finalizado");
        rbA.setText("");
        rbB.setText("");
        rbC.setText("");
        rbD.setText("");
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Atención");
        alert.setContentText("\n" + mensaje + "\n");
        alert.showAndWait();
    }
}