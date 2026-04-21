package test;

import entidades.Cliente;
import java.util.Scanner;

public class TestCliente {
    public static void main(String[] args) throws Exception {

        Cliente cliente = new Cliente();
        Scanner scanner = new Scanner(System.in);

        // Iniciar cuestionario
        String respuesta = cliente.enviar("INICIAR");
        System.out.println("Servidor: " + respuesta);

        while (true) {

            System.out.print("Ingrese su respuesta (A, B, C o D): ");
            String opcion = scanner.next().toUpperCase();

            respuesta = cliente.enviar(opcion);
            System.out.println("Servidor: " + respuesta);

            if (respuesta.startsWith("FINAL")) {
                break;
            }
        }

        cliente.cerrar();
    }
}