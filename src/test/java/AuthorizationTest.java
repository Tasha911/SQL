import com.codeborne.selenide.Selenide;
import data.DataHelper;
import data.DatabaseHelper;
import lombok.SneakyThrows;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import page.LoginPage;

public class AuthorizationTest {

    @BeforeEach
    void setUpEach() {
        Selenide.open("http://localhost:9999");
    }

    @AfterAll
    static void tearDown() {
        DatabaseHelper.clear();
    }

    @Test
    @SneakyThrows
    void testSignIn() {
        var user = DataHelper.getUser();

        var loginPage = new LoginPage();
        loginPage.login(user.getLogin(), user.getPassword());

        Thread.sleep(1_000L); // ожидание кода

        var verifyCodePage = loginPage.nextPage();
        var authCode = DataHelper.getAuthCodeByUserId(user.getId());
        verifyCodePage.verify(authCode);

        var dashboardPage = verifyCodePage.nextPage();
    }

}
