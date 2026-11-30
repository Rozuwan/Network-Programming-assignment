
import java.net.*;
import java.text.*;
import java.util.Date;
import java.io.*;

public class Question2 {

    public Date getDateFromNetwork() throws IOException, ParseException {
        try (Socket socket = new Socket("time.nist.gov", 13)) {
            socket.setSoTimeout(15000);

            InputStream in = socket.getInputStream();
            StringBuilder time = new StringBuilder();

            InputStreamReader reader = new InputStreamReader(in, "ASCII");

            for (int c = reader.read(); c != -1; c = reader.read()) {
                time.append((char) c);
            }

            return parseDate(time.toString());
        }
    }

    static Date parseDate(String s) throws ParseException {
        String[] pieces = s.trim().split("\\s+");

        String dateTime = pieces[1] + " " + pieces[2] + " UTC";

        DateFormat format = new SimpleDateFormat("yy-MM-dd HH:mm:ss z");

        return format.parse(dateTime);
    }

    public static void main(String[] args) {
        try {
            Question2 daytime = new Question2();
            System.out.println(daytime.getDateFromNetwork());
        } catch (IOException | ParseException ex) {
            System.err.println(ex);
        }
    }
}
