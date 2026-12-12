
import java.io.*;
import javax.net.ssl.*;

public class SecureServer {

    public static void main(String[] args) {

        int port = 1422;

        System.setProperty(
            "javax.net.ssl.keyStore", "jnp4e.keys");

        System.setProperty(
            "javax.net.ssl.keyStorePassword", "password123");

        SSLServerSocketFactory factory =
            (SSLServerSocketFactory)
            SSLServerSocketFactory.getDefault();

        try {
            SSLServerSocket serverSocket =
                (SSLServerSocket) factory.createServerSocket(port);

            System.out.println(
                "Secure Server listening on port " + port + "...");

            while (true) {

                SSLSocket socket =
                    (SSLSocket) serverSocket.accept();

                System.out.println(
                    socket + " Client Accepted and connected......");

                BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

                PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

                String msgFromClient = in.readLine();

                System.out.println("Client sent: " + msgFromClient);

                out.println(
                    "ACK from SecureServer: received [" +
                    msgFromClient + "]");

                socket.close();
            }

        } catch (IOException e) {
            System.err.println(e);
        }
    }
}
