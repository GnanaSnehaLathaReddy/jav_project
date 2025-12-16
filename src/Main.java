package src;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            // Choose cipher
            System.out.print("Choose cipher (AES/XOR): ");
            String choice = scanner.nextLine();
            MyCipher cipher;
            if (choice.equalsIgnoreCase("AES")) {
                cipher = new AESCipher("MasterKey123"); // must match AESCipher key length fix
            } else {
                cipher = new XorCipher((byte) 42);
            }

            Vault vault = new SimpleVault("data/vault.dat", cipher);

            // Main loop
            while (true) {
                System.out.println("\n=== PASSWORD VAULT ===");
                System.out.println("1. Add password");
                System.out.println("2. Get password");
                System.out.println("3. Delete password");
                System.out.println("4. Export vault");
                System.out.println("5. Exit");
                System.out.print("Choice: ");

                String line = scanner.nextLine();
                int choiceNum;
                try {
                    choiceNum = Integer.parseInt(line.trim());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number 1-5.");
                    continue;
                }

                try {
                    switch (choiceNum) {
                        case 1 -> {
                            System.out.print("Service: ");
                            String service = scanner.nextLine();
                            System.out.print("Username: ");
                            String username = scanner.nextLine();
                            System.out.print("Password: ");
                            String password = scanner.nextLine();

                            PasswordValidator.validate(password);
                            vault.addEntry(new PasswordEntry(service, username, password));
                            System.out.println("Password stored securely.");
                        }
                        case 2 -> {
                            System.out.print("Service: ");
                            String service = scanner.nextLine();
                            PasswordEntry entry = vault.getEntry(service);
                            if (entry == null) {
                                System.out.println("Entry not found.");
                            } else {
                                System.out.println("Username: " + entry.getUsername());
                                System.out.println("Password: " + entry.getPassword());
                            }
                        }
                        case 3 -> {
                            System.out.print("Service to delete: ");
                            String service = scanner.nextLine();
                            vault.deleteEntry(service);
                            System.out.println("Password deleted successfully.");
                        }
                        case 4 -> {
                            System.out.print("Export path: ");
                            String exportPath = scanner.nextLine();
                            vault.exportVault(exportPath);
                            System.out.println("Vault exported successfully.");
                        }
                        case 5 -> {
                            System.out.println("Exiting...");
                            return;
                        }
                        default -> System.out.println("Invalid choice. Enter a number 1-5.");
                    }
                } catch (WeakPasswordException e) {
                    System.out.println("Weak password: " + e.getMessage());
                } catch (AuthFailedException e) {
                    System.out.println("Auth error: " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        }
    }
} 
