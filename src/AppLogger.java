import java.io.*;
import java.time.LocalDateTime;

public class AppLogger {

    private static final String FILE = "full_logs.txt";

    public static void log(String msg) {

        try {
            FileWriter fw = new FileWriter(FILE, true);
            PrintWriter pw = new PrintWriter(fw);

            pw.println(LocalDateTime.now() + " [INFO] " + msg);

            pw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void error(Exception e) {

        try {
            FileWriter fw = new FileWriter(FILE, true);
            PrintWriter pw = new PrintWriter(fw);

            pw.println(LocalDateTime.now() + " [ERROR] ");

            e.printStackTrace(pw);

            pw.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}