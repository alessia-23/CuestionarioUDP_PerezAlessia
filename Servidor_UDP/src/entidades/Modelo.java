package entidades;

// Se realizan arreglos para las preguntas
// Para las opciones se usa una matriz, porque cada pregunta tiene 4 respuestas
public class Modelo {

    private String[] preguntas = {
            "¿Cuál es el lenguaje más usado en desarrollo web?",
            "¿Cuál de los siguientes es un lenguaje compilado?",
            "¿Qué es un endpoint en una API?",
            "¿Qué significa MVC?",
            "¿Cuál base de datos es NoSQL?",
            "¿Qué protocolo usa TCP/IP para la web?",
            "¿Qué hace el backend en una aplicación?"
    };

    private String[][] opciones = {
            {"Java", "Python", "JavaScript", "C++"},
            {"Python", "JavaScript", "Java", "HTML"},
            {"Una base de datos", "Una URL que recibe peticiones", "Un servidor físico", "Un lenguaje"},
            {"Modelo Vista Controlador", "Main View Controller", "Method Variable Class", "Modelo Variable Control"},
            {"MySQL", "PostgreSQL", "MongoDB", "Oracle"},
            {"FTP", "HTTP", "SMTP", "UDP"},
            {"Diseña la interfaz", "Gestiona lógica y datos", "Solo muestra imágenes", "No hace nada"}
    };

    private String[] respuestasCorrectas = {
            "C", // JavaScript
            "C", // Java
            "B", // Endpoint
            "A", // MVC
            "C", // MongoDB
            "B", // HTTP
            "B"  // Backend
    };

    // Este método devuelve la pregunta completa con sus 4 opciones
    // Se separa con | para luego poder dividirlo en el cliente
    public String obtenerPreguntaCompleta(int indice) {
        return preguntas[indice] + "|" +
                opciones[indice][0] + "|" +
                opciones[indice][1] + "|" +
                opciones[indice][2] + "|" +
                opciones[indice][3];
    }

    // Aquí se valida si la respuesta del usuario es la correcta
    public boolean validarRespuesta(int indice, String respuestaUsuario) {
        return respuestasCorrectas[indice].equalsIgnoreCase(respuestaUsuario);
    }

    // Devuelve el total de preguntas del cuestionario
    public int totalPreguntas() {
        return preguntas.length;
    }
}