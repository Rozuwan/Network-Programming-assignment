
import java.io.*;
import java.net.*;

public class UDPClient {

    public static void main(String[] args) throws Exception {

        System.out.println("Enter the text:");

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        DatagramSocket ss = new DatagramSocket();

        InetAddress ia = InetAddress.getByName("localhost");

        byte[] receiveData = new byte[1024];

        String sen = br.readLine();

        byte[] sendData = sen.getBytes();

        // Sending packet to server
        DatagramPacket sndPkt = new DatagramPacket(
            sendData, sendData.length, ia, 9876
        );

        ss.send(sndPkt);

        // Receiving server response
        DatagramPacket revPkt = new DatagramPacket(
            receiveData, receiveData.length
        );

        ss.receive(revPkt);

        String modifiedSen = new String(
            revPkt.getData(), 0, revPkt.getLength()
        );

        System.out.println("From Server: " + modifiedSen);

        ss.close();
    }
}
