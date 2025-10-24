import java.util.regex.*;

public class UserValidation {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern USERNAME_PATTERN = Pattern.compile("^[A-Za-z0-9_]{3,20}$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^(?:(?:010|011|012|015)\\d{8}|20(?:10|11|12|15)\\d{8})$");
    private static final Pattern NATIONAL_ID_DIGITS = Pattern.compile("^[0-9]{14}$");

    public static boolean validate_email(String email) {
        if (email == null) return false;
        email = email.trim();
        if (email.isEmpty() || email.contains(" ")) return false;
        return EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean validate_username(String username) {
        if (username == null) return false;
        username = username.trim();
        if (username.isEmpty()) return false;
        return USERNAME_PATTERN.matcher(username).matches();
    }

    public static boolean validate_phone_number(String phone) {
        if (phone == null) return false;
        phone = phone.trim();
        if (phone.isEmpty()) return false;
        return PHONE_PATTERN.matcher(phone).matches();
    }

    public static boolean validate_national_id(String id) {
        if (id == null) return false;
        id = id.trim();
        if (id.isEmpty()) return false;
        if (!NATIONAL_ID_DIGITS.matcher(id).matches()) return false;
        char first = id.charAt(0);
        if (first != '2' && first != '3') return false;
        int month = Integer.parseInt(id.substring(3, 5));
        int day = Integer.parseInt(id.substring(5, 7));
        int gov = Integer.parseInt(id.substring(7, 9));
        if (month < 1 || month > 12) return false;
        if (day < 1 || day > 31) return false;
        if (gov < 1 || gov > 88) return false;
        return true;
    }
}
