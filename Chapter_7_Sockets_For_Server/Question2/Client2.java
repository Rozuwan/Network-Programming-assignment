import java.io.DataInputStream;
import java.net.Socket;
import java.util.Date;

public class Client2 {
    public static void main(String[] args) throws Exception {
        try (Socket socket = new Socket("localhost", 37);
             DataInputStream in = new DataInputStream(socket.getInputStream())) {
            long time = in.readLong();
            System.out.println("Server time: " + new Date(time));
        }
    }
}
