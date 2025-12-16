package src;

public class PasswordValidator {

    public static void validate(String password) {
        if (password.length() < PolicyManager.minLength()) {
            throw new WeakPasswordException(
                    "Password must be at least " + PolicyManager.minLength() + " characters long."
            );
        }

        if (PolicyManager.requireUppercase() && !password.matches(".*[A-Z].*")) {
            throw new WeakPasswordException("Must contain at least one uppercase letter.");
        }

        if (PolicyManager.requireLowercase() && !password.matches(".*[a-z].*")) {
            throw new WeakPasswordException("Must contain at least one lowercase letter.");
        }

        if (PolicyManager.requireNumber() && !password.matches(".*[0-9].*")) {
            throw new WeakPasswordException("Must contain at least one number.");
        }

        if (PolicyManager.requireSpecial() && !password.matches(".*[^a-zA-Z0-9].*")) {
            throw new WeakPasswordException("Must contain at least one special character.");
        }

        double entropy = EntropyCalculator.calculate(password);
        if (entropy < PolicyManager.minEntropy()) {
            throw new WeakPasswordException(
                    "Password entropy too low (" + entropy + "). Minimum required: " +
                    PolicyManager.minEntropy()
            );
        }
    }
}
