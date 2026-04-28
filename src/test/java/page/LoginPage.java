package page;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class LoginPage {

    private final SelenideElement form = $(".Login_loginForm__1Hg13");
    private final SelenideElement loginField = form.$("[data-test-id=login] input");
    private final SelenideElement passwordField = form.$("[data-test-id=password] input");
    private final SelenideElement loginButton = form.$("[data-test-id=action-login]");
    private final SelenideElement errorMessage = form.$("[data-test-id=error-notification]");

    public LoginPage() {
        form.should(Condition.visible);
    }

    public void login(String login, String password) {
        loginField.setValue(login);
        passwordField.setValue(password);

        loginButton.click();
    }

    public VerifyCodePage nextPage() {
        return new VerifyCodePage();
    }

    public void hasErrorMessage(String expectedText) {
        errorMessage
                .should(Condition.visible)
                .should(Condition.text(expectedText));
    }

}
