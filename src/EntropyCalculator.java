package src;

public class EntropyCalculator {

    public static double calculate(String password) {
        boolean hasLower = false;
        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else hasSpecial = true;
        }

        int charset = 0;
        if (hasLower) charset += 26;
        if (hasUpper) charset += 26;
        if (hasDigit) charset += 10;
        if (hasSpecial) charset += 32;

        if (charset == 0) return 0;   // 🔴 prevents log(0)

        return password.length() * (Math.log(charset) / Math.log(2));
    }
}
