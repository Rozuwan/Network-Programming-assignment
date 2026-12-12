
import java.io.*;
import javax.net.ssl.*;

public class SecureClient {

    public static void main(String[] args) {

        String host = "localhost";
        int port = 1422;

        System.setProperty(
            "javax.net.ssl.trustStore", "clientstore.keys");

        System.setProperty(
            "javax.net.ssl.trustStorePassword", "password123");

        SSLSocketFactory factory =
            (SSLSocketFactory) SSLSocketFactory.getDefault();

        try {
            SSLSocket socket =
                (SSLSocket) factory.createSocket(host, port);

            socket.addHandshakeCompletedListener(
                new HandshakeCompletedListener() {

                    public void handshakeCompleted(
                        HandshakeCompletedEvent event) {

                        System.out.println(
                            "Handshake completed with cipher suite: "
                            + event.getCipherSuite());
                    }
                });

            System.out.println("Server Connected " + socket);

            PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true);

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

            out.println("Hello SecureServer from BCA 6th Sem Lab");

            String reply = in.readLine();

            System.out.println("Server reply: " + reply);

            socket.close();

        } catch (IOException e) {
            System.err.println(e);
        }
    }
}
