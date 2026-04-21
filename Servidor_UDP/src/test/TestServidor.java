package test;

import entidades.Servidor;

public class TestServidor {
    public static void main(String[] args) throws Exception {

        // Crear una instancia del servidor
        Servidor servidor = new Servidor();
        // Ejecutar el servidor en el puerto 5000
        servidor.preguntar(5000);
    }
}