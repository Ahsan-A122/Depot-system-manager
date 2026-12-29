package model;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
/** Thread-safe lazy Singleton event log. */
public final class Log {
    private static Log instance;

    private static final DateTimeFormatter TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final StringBuffer buffer = new StringBuffer();

    private Log() {
    }

    public static synchronized Log getInstance() {
        if (instance == null)instance = new Log();
        return instance;
    }

    public synchronized void logEvent(String message) {
        buffer.append("[").append(LocalDateTime.now().format(TIMESTAMP_FORMAT)).append("] ").append(String.valueOf(message)).append(System.lineSeparator());
    }

    public synchronized String getLogContents() {
        return buffer.toString();
    }

    public synchronized void writeToFile(String filePath)throws IOException {
        try(PrintWriter out = new PrintWriter(new OutputStreamWriter(new FileOutputStream(filePath), StandardCharsets.UTF_8))) {
            out.print(buffer.toString());
            if (out.checkError())throw new IOException("Unable to write log file");
        }
    }

    public synchronized void clear() {
        buffer.setLength(0);
    }
}
