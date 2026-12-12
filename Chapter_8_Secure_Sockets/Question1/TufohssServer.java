
import java.io.*;
import javax.net.ssl.*;

public class TufohssServer {

    public static void main(String[] args) {

        int port = 8443;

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
                "Server is listening on port " + port);

            SSLSocket socket =
                (SSLSocket) serverSocket.accept();

            System.out.println("Client connected!");

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true);

            String request = in.readLine();

            System.out.println("Client Request: " + request);

            out.println("Secure connection successful!");

            socket.close();
            serverSocket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
