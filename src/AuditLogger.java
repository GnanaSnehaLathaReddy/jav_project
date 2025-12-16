package src;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AuditLogger {
    private static final String LOG_FILE = "audit_log.txt";

    public static void log(String action, String target, String result) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            writer.write(timestamp + " | " + action + " | " + target + " | " + result);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
