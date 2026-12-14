import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class BasicServer {
    // Puerto para el servidor
    public static final int PORT = 6767;

    public static void start() throws IOException {
        // Clase para lanzar el servidor
        ServerSocket serverSocket = null;
        Socket socket = null;

        // Arranco el servidor
        try {
            serverSocket = new ServerSocket(PORT);
        } catch (IOException e) {
            System.err.println("Error al iniciar el servidor: " + e.getMessage());
            return;
        }

        // El servidor está corriendo y esperando conexiones
        System.out.println("Servidor iniciado en el puerto " + PORT);
        try{
            // Un servidor activo
            socket = serverSocket.accept();
            // Aqui el servidor acepta la conexion del cliente
            System.out.println("Conexion aceptada desde " + socket.getInetAddress().getHostAddress());
            // Aqui comenzamos a recibir datos del cliente
            // Canal de entrada. Datos del cliente
            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream()));
            // Canal de salida. Datos hacia el cliente
            PrintWriter salida = new PrintWriter(
                    new BufferedOutputStream(
                            socket.getOutputStream()), true
            );
        } catch (IOException e) {
            System.err.println("Error al aceptar la conexión: " + e.getMessage());
        } finally {
            // Cierro el socket y el servidor
            if (socket != null) {
                try {
                    socket.close();
                } catch (IOException e) {
                    System.err.println("Error al cerrar el socket: " + e.getMessage());
                }
            }
            if (serverSocket != null) {
                try {
                    serverSocket.close();
                } catch (IOException e) {
                    System.err.println("Error al cerrar el servidor: " + e.getMessage());
                }
            }
        }
    }
}
