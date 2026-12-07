import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Date;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Question5 {
    public static final int PORT = 13;
    private static final Logger requestLogger = Logger.getLogger("requests");
    private static final Logger errorLogger = Logger.getLogger("errors");

    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(50);
        try (ServerSocket server = new ServerSocket(PORT)) {
            System.out.println("Logging daytime server listening on port " + PORT);
            while (true) {
                try {
                    Socket connection = server.accept();
                    pool.submit(new DaytimeTask(connection));
                } catch (IOException ex) {
                    errorLogger.log(Level.SEVERE, "Accept error", ex);
                } catch (RuntimeException ex) {
                    errorLogger.log(Level.SEVERE, "Unexpected error: " + ex.getMessage(), ex);
                }
            }
        } catch (IOException ex) {
            errorLogger.log(Level.SEVERE, "Couldn't start server", ex);
        } finally {
            pool.shutdown();
        }
    }

    private static class DaytimeTask implements Callable<Void> {
        private final Socket connection;

        DaytimeTask(Socket connection) {
            this.connection = connection;
        }

        @Override
        public Void call() {
            try (Socket client = connection) {
                Date now = new Date();
                // Log the request before replying in case the client disconnects
                requestLogger.info(now + " " + client.getRemoteSocketAddress());
                Writer out = new OutputStreamWriter(client.getOutputStream());
                out.write(now.toString() + "\r\n");
                out.flush();
            } catch (IOException ex) {
                // Client disconnected; this is not a server error
            }
            return null;
        }
    }
}
