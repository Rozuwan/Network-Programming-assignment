import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Date;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Question4 {
    public static final int PORT = 13;

    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(50);
        try (ServerSocket server = new ServerSocket(PORT)) {
            System.out.println("Pooled daytime server listening on port " + PORT);
            while (true) {
                try {
                    Socket connection = server.accept();
                    pool.submit(new DaytimeTask(connection));
                } catch (IOException ex) {
                    System.err.println("Accept error: " + ex.getMessage());
                }
            }
        } catch (IOException ex) {
            System.err.println("Server error: " + ex.getMessage());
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
                Writer out = new OutputStreamWriter(client.getOutputStream());
                Date now = new Date();
                out.write(now.toString() + "\r\n");
                out.flush();
            } catch (IOException ex) {
                System.err.println("Client error: " + ex.getMessage());
            }
            return null;
        }
    }
}
