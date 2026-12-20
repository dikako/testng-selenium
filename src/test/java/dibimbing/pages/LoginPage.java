package dibimbing.pages;

import dibimbing.core.BaseTest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.assertj.core.api.Assertions;
import org.assertj.core.api.SoftAssertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
    private static final Logger log = LogManager.getLogger(LoginPage.class);

    @FindBy(id = "user-name")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorAlert;

    @FindBy(css = "[data-test='error2']")
    private WebElement errorAlert2;

    @FindBy(css = "[data-test='error3']")
    private WebElement errorAlert3;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToHomePage() {
        driver.get(BaseTest.getConfig("test.url")); // -> https://www.saucedemo.com
    }

    public void login(String username, String password) {
        log.error("Login test using username: {}", username); // --> Login test using username: test_user
        usernameInput.sendKeys(username);

        wait(2000); // only for demo don't use on your real project!!
        passwordInput.sendKeys(password);

        wait(2000); // only for demo don't use on your real project!!
        loginButton.click();
    }

    public void assertFailedLoginAlert() {
        Assertions.assertThat(errorAlert.isDisplayed())
          .as("Login error must be displayed")
          .withFailMessage("Login error is not displayed")
          .isTrue();
    }

    public void softAssertFailedLoginAlert() {
        SoftAssertions softAssertions = new SoftAssertions();

        // Check 1 -> Berhasil
        softAssertions.assertThat(errorAlert.isDisplayed())
          .as("Login error must be displayed")
          .isTrue();

        // Check 1 -> Gagal
        softAssertions.assertThat(errorAlert2.isDisplayed())
          .as("Login error must be displayed")
          .isTrue();

        // Check 1 -> Gagal
        softAssertions.assertThat(errorAlert3.isDisplayed())
          .as("Login error must be displayed")
          .isTrue();

        softAssertions.assertAll();
    }

    private void wait(int n) {
      try {
        Thread.sleep(n);
      } catch (InterruptedException e) {
        throw new RuntimeException(e);
      }
    }
}
