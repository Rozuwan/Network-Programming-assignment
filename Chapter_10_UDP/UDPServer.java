
import java.net.*;

public class UDPServer {

    public static void main(String[] args) throws Exception {

        DatagramSocket ss = new DatagramSocket(9876);

        byte[] receiveData = new byte[1024];

        System.out.println("UDP Server is waiting for client...");

        while (true) {

            // Receiving client packet
            DatagramPacket revPkt = new DatagramPacket(
                receiveData, receiveData.length
            );

            ss.receive(revPkt);

            String message = new String(
                revPkt.getData(), 0, revPkt.getLength()
            );

            System.out.println("Client says: " + message);

            // Sending response back to client
            byte[] sendData = message.getBytes();

            DatagramPacket sndPkt = new DatagramPacket(
                sendData,
                sendData.length,
                revPkt.getAddress(),
                revPkt.getPort()
            );

            ss.send(sndPkt);
        }
    }
}
