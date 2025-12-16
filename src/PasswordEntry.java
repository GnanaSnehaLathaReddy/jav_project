package src;

public class PasswordEntry {
    private final String service;
    private final String username;
    private String password; // make password mutable

    public PasswordEntry(String service, String username, String password) {
        this.service = service;
        this.username = username;
        this.password = password;
    }

    public String getService() {
        return service;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    // Add this setter
    public void setPassword(String password) {
        this.password = password;
    }

    // Example serialization/deserialization
    public String toFileString() {
        return service + "|" + username + "|" + password;
    }

    public static PasswordEntry fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 3) throw new IllegalArgumentException("Malformed line: " + line);
        return new PasswordEntry(parts[0], parts[1], parts[2]);
    }
}
