package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.WebDriverConditions.url;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class RegistrationPage {
    private final SelenideElement signUp = $("a[href*='register']");
    private final SelenideElement firstName = $("#create_first");
    private final SelenideElement lastName  = $("#create_last");
    private final SelenideElement email     = $("#create_email");
    private final SelenideElement password  = $(byAttribute("name", "create_password"));
    private final SelenideElement confirm   = $("#create_passwordmatch");
    private final SelenideElement form = $("#register-validate");
    private final SelenideElement submitBtn = $("button[type='submit']");
    private final SelenideElement pwdText = $(".pwdText");
    private final SelenideElement logout = $("a[href='logout.cshtml']");
    private final SelenideElement goToAccountLogin = $("div.signup a[href='login.cshtml']");

    private ElementsCollection errorBox() {
        return $$(".alert.alert-error, label.error, .validation-summary-errors, #errors");
    }

    @Step("Открыть форму регистрации")
    public RegistrationPage openForm() {
        open("/"); // главная / логин
        signUp.shouldBe(visible).click();
        webdriver().shouldHave(urlContaining("/register"));
        form.shouldBe(visible);
        return this;
    }

    @Step("Заполнить поля: {fn} {ln}, email={em}")
    public RegistrationPage fill(String fn, String ln, String em, String pw, String pw2) {
        if (fn != null) firstName.setValue(fn);
        if (ln != null) lastName.setValue(ln);
        if (em != null) email.setValue(em);
        if (pw != null) password.setValue(pw);
        if (pw2 != null) confirm.setValue(pw2);

        return this;
    }

    @Step("Отправить форму регистрации")
    public RegistrationPage submit() {
        submitBtn.shouldBe(enabled).click();
        return this;
    }

    @Step("Проверить регистрация не прошла")
    public RegistrationPage shouldStayOnRegisterPage() {
        webdriver().shouldHave(urlContaining("/register.cshtml"));
        form.shouldBe(visible);
        return this;
    }

    @Step("Проверить что регистрация прошла")
    public RegistrationPage shouldBeOnCalendarPage() {
        webdriver().shouldHave(url("https://log.finalsurge.com/"));
        logout.shouldBe(visible);
        return this;
    }

    @Step("Проверить наличие сообщения об ошибке, содержащее текст: {part}")
    public RegistrationPage shouldSeeErrorContaining(String part) {
        errorBox()
                .findBy(text(part))
                .shouldBe(visible);
        return this;
    }

    @Step("Выйти из аккаунта")
    public RegistrationPage logout() {
        logout.shouldBe(visible).click();
        return this;
    }

    @Step("Перейти на страницу логина")
    public RegistrationPage goToAccountLogin() {
        goToAccountLogin.shouldBe(visible).click();
        webdriver().shouldHave(urlContaining("/login.cshtml"));
        return this;
    }

    @Step("Ввести пароль: {pw}")
    public RegistrationPage typePassword(String pw) {
        password.setValue(pw);
        return this;
    }

    @Step("Проверить, что индикатор пароля показывает: {expected}")
    public RegistrationPage shouldSeePasswordStrength(String expected) {
        pwdText.shouldBe(visible).shouldHave(text(expected));
        return this;
    }
}

