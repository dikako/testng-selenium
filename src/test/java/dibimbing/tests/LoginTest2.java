package dibimbing.tests;

import dibimbing.core.BaseTest;
import dibimbing.core.DriverManager;
import dibimbing.core.TestUtils;
import dibimbing.pages.LoginPage;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest2 extends BaseTest {

    @Test
    public void testLogin() {
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.navigateToHomePage();
        loginPage.login(getConfig("test.username"), getConfig("test.password")); // Output log: Login test using username: standard_user
    }

    @Test
    public void testFailedLogin() {
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.navigateToHomePage();
        loginPage.login("salah", "salah");
        loginPage.softAssertFailedLoginAlert();
    }

    @Test
    public void testSoftAssert() {
        String username = "admin";
        String password = "secret";
        boolean isLoggedIn = true;

        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(username)
          .as("Username must be 'admin'")
          .isEqualTo("admin!");
        softly.assertThat(password.length())
          .as("Password must have at least 6 characters")
          .isGreaterThanOrEqualTo(62);
        softly.assertThat(isLoggedIn)
          .as("User must be logged in")
          .isTrue();

        // collect & report all failures
        softly.assertAll();
    }

    @DataProvider(name = "loginWrongData")
    public Object[][] getLoginWrongData() {
        return new Object[][] {
          {"salah", "salah"},
          {"salah1", "salah1"},
          {"salah2", "salah2"},
          {"salah3", "salah3"},
          {"salah4", "salah4"}
        };
    }

    @Test(dataProvider = "loginWrongData")
    public void testFailedLoginWrongData(String username, String password) {
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.navigateToHomePage();
        loginPage.login(username, password);
        loginPage.assertFailedLoginAlert();
    }

    @DataProvider(name = "loginWrongDataXLSX")
    public Object[][] getLoginWrongDataXLSX() {
        return TestUtils.getTestData(
          "src/test/resources/testdata/testdata.xlsx",
          "wrong-login-data"
        );
    }

    @Test(dataProvider = "loginWrongDataXLSX")
    public void testFailedLoginWrongDataXLSX(String username, String password) {
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.navigateToHomePage();
        loginPage.login(username, password);
        loginPage.assertFailedLoginAlert();
    }
}
