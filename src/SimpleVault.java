package src;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class SimpleVault implements Vault {

    private final Map<String, PasswordEntry> entries = new HashMap<>();
    private final String filePath;
    private final MyCipher cipher;

    public SimpleVault(String filePath, MyCipher cipher) {
        this.filePath = filePath;
        this.cipher = cipher;
        new File(filePath).getParentFile().mkdirs();
        load();
    }

    @Override
    public void addEntry(PasswordEntry entry) {
        // STORE PLAINTEXT IN MEMORY
        entries.put(entry.getService(), entry);
        save();
        AuditLogger.log("ADD", entry.getService(), "Success");
    }

    @Override
    public PasswordEntry getEntry(String service) {
        PasswordEntry entry = entries.get(service);
        AuditLogger.log("RETRIEVE", service,
                entry != null ? "Success" : "Failed: Not found");
        return entry;
    }

    @Override
    public void deleteEntry(String service) throws AuthFailedException {
        if (!entries.containsKey(service)) {
            AuditLogger.log("DELETE", service, "Failed: Not found");
            throw new AuthFailedException("Service not found: " + service);
        }
        entries.remove(service);
        save();
        AuditLogger.log("DELETE", service, "Success");
    }

    @Override
    public void exportVault(String exportPath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(exportPath))) {
            for (PasswordEntry e : entries.values()) {
                // EXPORT PLAINTEXT (already decrypted)
                writer.write(e.toFileString());
                writer.newLine();
            }
        }
        AuditLogger.log("EXPORT", exportPath, "Success");
    }

    private void save() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (PasswordEntry e : entries.values()) {
                // ENCRYPT ONLY HERE
                writer.write(cipher.encrypt(e.toFileString()));
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void load() {
        File file = new File(filePath);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                try {
                    String decrypted = cipher.decrypt(line);
                    PasswordEntry entry = PasswordEntry.fromFileString(decrypted);
                    entries.put(entry.getService(), entry);
                } catch (Exception ex) {
                    System.out.println("Skipping malformed vault entry");
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}