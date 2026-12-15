
import java.io.IOException;
import java.net.*;

public class VerifyMulticastReceiver {

    private static final String MULTICAST_HOST = "224.0.0.3";
    private static final int PORT = 8888;

    public static void main(String[] args) {

        try {

            // Resolve multicast address
            InetAddress address =
                InetAddress.getByName(MULTICAST_HOST);

            // Verify multicast address
            if (!address.isMulticastAddress()) {
                System.out.println("Not a multicast address!");
                return;
            }

            System.out.println(
                "Verified: " + address + " is a valid multicast address."
            );

            // Create multicast socket
            try (MulticastSocket socket = new MulticastSocket(PORT)) {

                // Join multicast group
                socket.joinGroup(address);

                System.out.println("Successfully joined multicast group.");
                System.out.println("Waiting to receive multicast data...\n");

                byte[] buffer = new byte[1024];

                DatagramPacket packet =
                    new DatagramPacket(buffer, buffer.length);

                // Receive multicast message
                socket.receive(packet);

                String receivedMessage = new String(
                    packet.getData(),
                    0,
                    packet.getLength(),
                    "UTF-8"
                );

                System.out.println(
                    "=== Multicast Data Received Successfully ==="
                );

                System.out.println(
                    "Sender IP Address : " +
                    packet.getAddress().getHostAddress()
                );

                System.out.println(
                    "Sender Port       : " + packet.getPort()
                );

                System.out.println(
                    "Message Content   : " + receivedMessage
                );

                // Leave multicast group
                socket.leaveGroup(address);

                System.out.println("Left multicast group successfully.");

            }

        } catch (IOException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
