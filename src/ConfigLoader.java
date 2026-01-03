import java.io.FileInputStream;
import java.util.Properties;

public class ConfigLoader {

    private static long timeWindowSeconds = 120;

    static {
        try {
            Properties props = new Properties();
            props.load(new FileInputStream("config.properties"));
            timeWindowSeconds =
                    Long.parseLong(props.getProperty("time.window.seconds"));
        } catch (Exception e) {
            System.out.println("⚠ Using default time window: 120 seconds");
        }
    }

    public static long getTimeWindowSeconds() {
        return timeWindowSeconds;
    }
}
