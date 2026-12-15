
import java.io.IOException;
import java.net.*;

public class MulticastSenderTest {

    private static final String MULTICAST_HOST = "224.0.0.3";
    private static final int PORT = 8888;

    public static void main(String[] args) {

        try {

            InetAddress group =
                InetAddress.getByName(MULTICAST_HOST);

            String message = "Hello from Multicast Sender!";

            byte[] msgBytes = message.getBytes("UTF-8");

            // Create multicast packet
            DatagramPacket packet = new DatagramPacket(
                msgBytes,
                msgBytes.length,
                group,
                PORT
            );

            // Send multicast message
            try (DatagramSocket socket = new DatagramSocket()) {

                socket.send(packet);

                System.out.println(
                    "Sent multicast message to " +
                    MULTICAST_HOST + ":" + PORT
                );
            }

        } catch (IOException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
