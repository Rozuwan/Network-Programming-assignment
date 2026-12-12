
import java.io.*;
import javax.net.ssl.*;

public class TufohssClient {

    public static void main(String[] args) {

        int port = 443;
        String host = "fohss.tu.edu.np";

        SSLSocketFactory factory =
            (SSLSocketFactory) SSLSocketFactory.getDefault();

        SSLSocket socket = null;

        try {
            socket = (SSLSocket) factory.createSocket(host, port);

            // Enable all the cipher suites
            String[] supported = socket.getSupportedCipherSuites();
            socket.setEnabledCipherSuites(supported);

            // Handshake event listener
            socket.addHandshakeCompletedListener(
                new HandshakeCompletedListener() {
                    public void handshakeCompleted(
                        HandshakeCompletedEvent event) {

                        System.out.println(
                            "Handshake Complete: " +
                            event.getCipherSuite());
                    }
                });

            Writer out = new OutputStreamWriter(
                socket.getOutputStream(), "UTF-8");

            out.write("GET / HTTP/1.1\r\n");
            out.write("Host: " + host + "\r\n");
            out.write("\r\n");
            out.flush();

            // Read response
            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

            String s;

            while (!(s = in.readLine()).equals("")) {
                System.out.println(s);
            }

            System.out.println();

            int c;
            while ((c = in.read()) != -1) {
                System.out.write(c);
            }

        } catch (IOException ex) {
            System.err.println(ex);
        } finally {
            try {
                if (socket != null)
                    socket.close();
            } catch (IOException e) {
            }
        }
    }
}
