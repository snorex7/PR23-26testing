import io.qameta.allure.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.RegistrationPage;

import static org.testng.Assert.*;

@Epic("Registration")
@Feature("FinalSurge Registration Form")
@Owner("Хохулин Александр")
public class RegistrationNegativeTest extends BaseTest {

    @Test(description = "Пустая форма: проверка обязательности полей")
    @Severity(SeverityLevel.CRITICAL)
    public void emptyForm_ShowsRequiredErrors() {
        new RegistrationPage()
                .openForm()
                .submit()
                .shouldStayOnRegisterPage()
                .shouldSeeErrorContaining("This field is required.");
    }

    @Test(description = "Невалидный email: формат без '@' или TLD")
    @Severity(SeverityLevel.CRITICAL)
    public void invalidEmail_ShowsFormatError() {
        new RegistrationPage()
                .openForm()
                .fill("Ivan", "Petrov", "not-an-email", "Abc12345!", "Abc12345!")
                .submit()
                .shouldSeeErrorContaining("Please enter a valid email address.");
    }

    @Test(description = "Слишком короткий пароль")
    @Severity(SeverityLevel.CRITICAL)
    public void shortPassword_PasswordPolicyError() {
        new RegistrationPage()
                .openForm()
                .fill("Ivan", "Petrov", "ivan.petrov@example.com", "123", "123")
                .submit()
                .shouldSeeErrorContaining("Please enter a Password value with at least one number, lower-case letter, and upper-case letter between 7 and 15 characters in length.");
    }

    @Test(description = "Несовпадение паролей")
    @Severity(SeverityLevel.CRITICAL)
    public void mismatchPasswords_ErrorShown() {
        new RegistrationPage()
                .openForm()
                .fill("Ivan", "Petrov", "ivan.petrov@example.com", "Abc12345!", "Abc12345?")
                .submit()
                .shouldSeeErrorContaining("Error: The passwords you entered did not match.");
    }

    @Test(description = "Регистрация пользователя с email который был зарегистирован")
    @Severity(SeverityLevel.CRITICAL)
    public void againRegistration_ShowsError() {
        String email = "mail" + System.currentTimeMillis() + "@example.com";

        RegistrationPage page = new RegistrationPage();

        page.openForm()
                .fill("Ivan", "Petrov", email, "Abc12345!", "Abc12345!")
                .submit();

        page.logout()
                .goToAccountLogin();

        page.openForm()
                .fill("Ivan", "Petrov", email, "Abc12345!", "Abc12345!")
                .submit()
                .shouldStayOnRegisterPage()
                .shouldSeeErrorContaining("There is already a user account associated with this Email Address. Please retrieve your password or create an account with a different address.");
    }

    @Test(description = "Индикатор сложности пароля")
    @Severity(SeverityLevel.CRITICAL)
    public void passwordStrength_Weak() {
        new RegistrationPage()
                .openForm()
                .typePassword("52")
                .shouldSeePasswordStrength("Weak");
    }

    @Test(description = "Регистрация e-mail с кириллицей")
    @Severity(SeverityLevel.CRITICAL)
    public void registration_CyrillicMail() {
        String email = "маил" + System.currentTimeMillis() + "@маил.ком";

        new RegistrationPage()
                .openForm()
                .fill("Иван", "Петров", email, "Abc12345!", "Abc12345!")
                .submit()
                .shouldBeOnCalendarPage();
    }

    @Test(description = "Регистрация пользователя с пробелом в имени и фамилии")
    @Severity(SeverityLevel.CRITICAL)
    public void invalidFirstAndLastName_ShowsRequiredErrors() {
        new RegistrationPage()
                .openForm()
                .fill("    ", "    ", "ivan.petrov@example.com", "123", "123")
                .submit()
                .shouldSeeErrorContaining("This field is required.");
    }

    @Test(description = "Регистрация пользователя с пробелом в имени и фамилии")
    @Severity(SeverityLevel.CRITICAL)
    public void invalidEmail_EnterSpace() {
        new RegistrationPage()
                .openForm()
                .fill("Ivan", "Petrov", "ivan petrov@example.com", "Abc12345!", "Abc12345!")
                .submit()
                .shouldSeeErrorContaining("Please enter a valid email address.");
    }
}