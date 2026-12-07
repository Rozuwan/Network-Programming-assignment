import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;

public class Client3 {
    public static void main(String[] args) throws Exception {
        try (Socket socket = new Socket("localhost", 13);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            System.out.println("Server time: " + in.readLine());
        }
    }
}
