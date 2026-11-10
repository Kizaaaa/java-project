package library.util;

/**
 * Input checks shared by the services.
 */
public final class Validator {

    private Validator() {
    }

    public static void requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " must not be empty");
        }
    }

    /** ISBN-13: twelve digits followed by a check digit computed with weights 1 and 3. */
    public static boolean isValidIsbn13(String isbn) {
        if (isbn == null || isbn.length() != 13) {
            return false;
        }
        int sum = 0;
        for (int i = 0; i < 12; i++) {
            char c = isbn.charAt(i);
            if (!Character.isDigit(c)) {
                return false;
            }
            int digit = c - '0';
            if (i % 2 == 0) {
                sum += digit;
            } else {
                sum += digit * 3;
            }
        }
        int check = (10 - (sum % 10)) % 10;
        return check == isbn.charAt(12) - '0';
    }
}
