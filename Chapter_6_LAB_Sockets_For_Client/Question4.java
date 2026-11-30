
import java.net.*;
import java.io.*;

public class Question4 {
    public static void main(String[] args) {

        String host = args.length > 0 ? args[0] : "localhost";

        for (int port = 1; port < 1024; port++) {
            try {
                Socket s = new Socket(host, port);

                System.out.println("There is a server on port "
                        + port + " of " + host);

                s.close();

            } catch (UnknownHostException ex) {
                System.err.println(ex);
                break;

            } catch (IOException ex) {
                // must not be a server on this port
            }
        }
    }
}
