import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Date;

public class Question2 {
    public static final int PORT = 37;

    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(PORT)) {
            System.out.println("Time server listening on port " + PORT);
            while (true) {
                try (Socket connection = server.accept()) {
                    // Write the current time as 8-byte binary data instead of text
                    DataOutputStream out = new DataOutputStream(connection.getOutputStream());
                    Date now = new Date();
                    out.writeLong(now.getTime());
                    out.flush();
                } catch (IOException ex) {
                    System.err.println("Client error: " + ex.getMessage());
                }
            }
        } catch (IOException ex) {
            System.err.println("Server error: " + ex.getMessage());
        }
    }
}
