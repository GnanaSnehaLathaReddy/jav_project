package src;

import java.io.IOException;

public interface Vault {
    void addEntry(PasswordEntry entry);
    PasswordEntry getEntry(String service);
    void deleteEntry(String service) throws AuthFailedException;
    void exportVault(String exportPath) throws IOException;
}
