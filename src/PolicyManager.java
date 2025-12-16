package src;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PolicyManager {
    private static final Properties props = new Properties();

    static {
        try {
            props.load(new FileInputStream("data/policies.cfg"));
        } catch (IOException e) {
            System.out.println("Could not load password policies.");
            e.printStackTrace();
        }
    }

    public static boolean requireUppercase() {
        return Boolean.parseBoolean(props.getProperty("REQUIRE_UPPERCASE", "true"));
    }

    public static boolean requireLowercase() {
        return Boolean.parseBoolean(props.getProperty("REQUIRE_LOWERCASE", "true"));
    }

    public static boolean requireNumber() {
        return Boolean.parseBoolean(props.getProperty("REQUIRE_NUMBER", "true"));
    }

    public static boolean requireSpecial() {
        return Boolean.parseBoolean(props.getProperty("REQUIRE_SPECIAL", "true"));
    }

    public static int minLength() {
        return Integer.parseInt(props.getProperty("MIN_LENGTH", "8"));
    }

    public static double minEntropy() {
        return Double.parseDouble(props.getProperty("MIN_ENTROPY", "40"));
    }
}
