import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Question1 {
    public static final int PORT = 5000;

    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(PORT)) {
            System.out.println("Echo server listening on port " + PORT);
            while (true) {
                try (Socket connection = server.accept()) {
                    System.out.println("Client connected.");
                    InputStream in = new BufferedInputStream(connection.getInputStream());
                    OutputStream out = connection.getOutputStream();
                    int c;
                    while ((c = in.read()) != -1) {
                        out.write(c);
                        out.flush();
                    }
                } catch (IOException ex) {
                    System.err.println("Client error: " + ex.getMessage());
                }
            }
        } catch (IOException ex) {
            System.err.println("Server error: " + ex.getMessage());
        }
    }
}
