package dibimbing.pages;

import org.assertj.core.api.Assertions;
import org.assertj.core.api.SoftAssertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
    private static final String URL = "https://www.saucedemo.com";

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
        driver.get(URL);
    }

    public void login(String username, String password) {
        usernameInput.sendKeys(username);

        wait(2000);
        passwordInput.sendKeys(password);

        wait(2000);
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
