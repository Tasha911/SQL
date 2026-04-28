package page;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class VerifyCodePage {

    private final SelenideElement form = $(".Verification_verificationForm__yQSMa");
    private final SelenideElement codeField = form.$("[data-test-id='code'] input");
    private final SelenideElement verifyButton = form.$("[data-test-id='action-verify']");

    public VerifyCodePage() {
        form.should(Condition.visible);
    }

    public void verify(String code) {
        codeField.setValue(code);

        verifyButton.click();
    }

    public DashboardPage nextPage() {
        return new DashboardPage();
    }

}
