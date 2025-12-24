package utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input != null) {
                PROPERTIES.load(input);
            }
        } catch (IOException e) {
            // If config can't be loaded, we simply fall back to defaults
        }
    }

    private ConfigReader() {
        // Utility class
    }

    public static String getProperty(String key) {
        return PROPERTIES.getProperty(key);
    }
}




