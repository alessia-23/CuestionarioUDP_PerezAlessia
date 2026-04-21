package entidades;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.HashMap;
import java.util.Map;

public class Servidor {

    private Modelo modelo = new Modelo();

    // Aquí se guarda en qué pregunta va cada cliente
    private Map<String, Integer> indicePorCliente = new HashMap<>();

    // Aquí se guarda cuántas correctas lleva cada cliente
    private Map<String, Integer> correctasPorCliente = new HashMap<>();

    // Aquí se guarda cuántas incorrectas lleva cada cliente
    private Map<String, Integer> incorrectasPorCliente = new HashMap<>();

    // Método principal del servidor
    public void preguntar(int puerto) throws Exception {

        // Crear el socket del servidor en el puerto indicado
        DatagramSocket socket = new DatagramSocket(puerto);
        System.out.println("Servidor corriendo en el puerto: " + puerto);

        while (true) {

            // Preparar buffer para recibir datos
            byte[] bufferE = new byte[1024];
            DatagramPacket entrada = new DatagramPacket(bufferE, bufferE.length);

            // Esperar mensaje del cliente
            socket.receive(entrada);

            // Convertir lo recibido a String
            String recibido = new String(entrada.getData(), 0, entrada.getLength()).trim();

            // Se crea un identificador del cliente con IP + puerto
            // Esto sirve para distinguir a cada cliente
            String clienteId = entrada.getAddress().toString() + ":" + entrada.getPort();

            String respuestaServidor = "";

            // Si el cliente recién inicia el cuestionario
            if (recibido.equalsIgnoreCase("INICIAR")) {

                // Inicializar valores para ese cliente
                indicePorCliente.put(clienteId, 0);
                correctasPorCliente.put(clienteId, 0);
                incorrectasPorCliente.put(clienteId, 0);

                // Enviar la primera pregunta
                respuestaServidor = "PREGUNTA|" + modelo.obtenerPreguntaCompleta(0);

            } else {

                // Si por alguna razón el cliente manda respuesta sin haber iniciado,
                // se controla eso para evitar errores
                if (!indicePorCliente.containsKey(clienteId)) {
                    respuestaServidor = "ERROR|Debe iniciar primero el cuestionario";
                } else {

                    // Obtener la pregunta actual del cliente
                    int indiceActual = indicePorCliente.get(clienteId);

                    // Validar si la respuesta enviada es correcta o incorrecta
                    if (modelo.validarRespuesta(indiceActual, recibido)) {
                        correctasPorCliente.put(clienteId, correctasPorCliente.get(clienteId) + 1);
                    } else {
                        incorrectasPorCliente.put(clienteId, incorrectasPorCliente.get(clienteId) + 1);
                    }

                    // Pasar a la siguiente pregunta
                    indiceActual++;

                    // Si aún hay más preguntas, mandar la siguiente
                    if (indiceActual < modelo.totalPreguntas()) {
                        indicePorCliente.put(clienteId, indiceActual);
                        respuestaServidor = "PREGUNTA|" + modelo.obtenerPreguntaCompleta(indiceActual);
                    } else {
                        // Si ya terminó, mandar el resultado final
                        int correctas = correctasPorCliente.get(clienteId);
                        int incorrectas = incorrectasPorCliente.get(clienteId);

                        respuestaServidor = "FINAL|" + correctas + "|" + incorrectas;

                        // Se limpia al cliente para que si vuelve a iniciar, empiece de cero
                        indicePorCliente.remove(clienteId);
                        correctasPorCliente.remove(clienteId);
                        incorrectasPorCliente.remove(clienteId);
                    }
                }
            }

            // Preparar respuesta del servidor
            byte[] bufferS = respuestaServidor.getBytes();
            DatagramPacket salida = new DatagramPacket(
                    bufferS,
                    bufferS.length,
                    entrada.getAddress(),
                    entrada.getPort()
            );

            // Enviar la respuesta al cliente
            socket.send(salida);
        }
    }
}