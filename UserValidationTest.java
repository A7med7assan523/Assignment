import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class UserValidationTest {
    @Test void test_valid_email_returns_true(){assertTrue(UserValidation.validate_email("user@example.com"));}
    @Test void test_email_missing_at_symbol_returns_false(){assertFalse(UserValidation.validate_email("userexample.com"));}
    @Test void test_email_missing_domain_returns_false(){assertFalse(UserValidation.validate_email("user@"));}
    @Test void test_email_invalid_tld_returns_false(){assertFalse(UserValidation.validate_email("user@mail.c"));}
    @Test void test_email_with_subdomain_returns_true(){assertTrue(UserValidation.validate_email("user@mail.company.com"));}
    @Test void test_email_with_valid_special_characters_returns_true(){assertTrue(UserValidation.validate_email("ramy.gomaa_21@mail.co"));}
    @Test void test_uppercase_email_returns_true(){assertTrue(UserValidation.validate_email("USER@MAIL.COM"));}
    @Test void test_email_with_space_returns_false(){assertFalse(UserValidation.validate_email("user name@mail.com"));}
    @Test void test_empty_email_returns_false(){assertFalse(UserValidation.validate_email("")); }
    @Test void test_null_email_returns_false(){assertFalse(UserValidation.validate_email(null));}

    @Test void test_valid_username_returns_true(){assertTrue(UserValidation.validate_username("ramy_gomaa"));}
    @Test void test_username_too_short_returns_false(){assertFalse(UserValidation.validate_username("ab"));}
    @Test void test_username_too_long_returns_false(){assertFalse(UserValidation.validate_username("ramygomaaisaverylongusername"));}
    @Test void test_username_with_spaces_returns_false(){assertFalse(UserValidation.validate_username("ramy gomaa"));}
    @Test void test_username_with_symbols_returns_false(){assertFalse(UserValidation.validate_username("ramy@123"));}
    @Test void test_username_with_digits_returns_true(){assertTrue(UserValidation.validate_username("ramy123"));}
    @Test void test_empty_username_returns_false(){assertFalse(UserValidation.validate_username("")); }
    @Test void test_null_username_returns_false(){assertFalse(UserValidation.validate_username(null));}

    @Test void test_valid_vodafone_number_returns_true(){assertTrue(UserValidation.validate_phone_number("01012345678"));}
    @Test void test_valid_orange_number_returns_true(){assertTrue(UserValidation.validate_phone_number("01234567890"));}
    @Test void test_valid_etisalat_number_returns_true(){assertTrue(UserValidation.validate_phone_number("01198765432"));}
    @Test void test_valid_we_number_returns_true(){assertTrue(UserValidation.validate_phone_number("01555555555"));}
    @Test void test_valid_vodafone_with_country_code_returns_true(){assertTrue(UserValidation.validate_phone_number("201012345678"));}
    @Test void test_valid_orange_with_country_code_returns_true(){assertTrue(UserValidation.validate_phone_number("201234567890"));}
    @Test void test_invalid_prefix_returns_false(){assertFalse(UserValidation.validate_phone_number("01812345678"));}
    @Test void test_phone_too_short_returns_false(){assertFalse(UserValidation.validate_phone_number("0101234567"));}
    @Test void test_phone_too_long_returns_false(){assertFalse(UserValidation.validate_phone_number("010123456789"));}
    @Test void test_phone_with_characters_returns_false(){assertFalse(UserValidation.validate_phone_number("01012abc678"));}
    @Test void test_empty_phone_returns_false(){assertFalse(UserValidation.validate_phone_number("")); }
    @Test void test_null_phone_returns_false(){assertFalse(UserValidation.validate_phone_number(null));}

    @Test void test_valid_national_id_returns_true(){assertTrue(UserValidation.validate_national_id("29812251234567"));}
    @Test void test_national_id_too_short_returns_false(){assertFalse(UserValidation.validate_national_id("2981225123456"));}
    @Test void test_national_id_too_long_returns_false(){assertFalse(UserValidation.validate_national_id("298122512345678"));}
    @Test void test_national_id_with_letters_returns_false(){assertFalse(UserValidation.validate_national_id("2981225AB34567"));}
    @Test void test_national_id_invalid_century_code_returns_false(){assertFalse(UserValidation.validate_national_id("19812251234567"));}
    @Test void test_national_id_invalid_month_returns_false(){assertFalse(UserValidation.validate_national_id("29813251234567"));}
    @Test void test_national_id_invalid_day_returns_false(){assertFalse(UserValidation.validate_national_id("29812323234567"));}
    @Test void test_national_id_invalid_governorate_returns_false(){assertFalse(UserValidation.validate_national_id("29812380034567"));}
    @Test void test_empty_national_id_returns_false(){assertFalse(UserValidation.validate_national_id("")); }
    @Test void test_null_national_id_returns_false(){assertFalse(UserValidation.validate_national_id(null));}
}
