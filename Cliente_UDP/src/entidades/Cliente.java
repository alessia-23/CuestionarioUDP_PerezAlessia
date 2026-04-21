package entidades;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Cliente {

    // El cliente usará un solo socket durante todo el cuestionario
    // Esto es importante para que mantenga el mismo puerto
    private DatagramSocket socket;
    private InetAddress direccion;
    private int puertoServidor;

    public Cliente() throws Exception {
        // Crear un solo socket para toda la ejecución del cliente
        socket = new DatagramSocket();

        // Definir la dirección del servidor
        direccion = InetAddress.getByName("localhost");

        // Definir el puerto del servidor
        puertoServidor = 5000;
    }

    public String enviar(String mensaje) throws Exception {

        // Convertir mensaje a bytes
        byte[] bufferS = mensaje.getBytes();

        // Crear paquete de salida con ip y puerto del servidor
        DatagramPacket salida = new DatagramPacket(bufferS, bufferS.length, direccion, puertoServidor);

        // Enviar mensaje al servidor
        socket.send(salida);

        // Preparar buffer para la respuesta
        byte[] bufferE = new byte[1024];
        DatagramPacket entrada = new DatagramPacket(bufferE, bufferE.length);

        // Esperar respuesta del servidor
        socket.receive(entrada);

        // Convertir respuesta a String y devolverla
        return new String(entrada.getData(), 0, entrada.getLength());
    }

    // Método para cerrar el socket cuando ya no se necesite
    public void cerrar() {
        if (socket != null && !socket.isClosed()) {
            socket.close();
        }
    }
}