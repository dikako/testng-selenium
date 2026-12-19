package dibimbing.tests;

import dibimbing.core.BaseTest;
import dibimbing.core.DriverManager;
import dibimbing.pages.LoginPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(groups = {"smoke", "p1"})
    public void testLogin1() {
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.navigateToHomePage();
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test(groups = {"smoke", "p2"})
    public void testLogin2() {
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.navigateToHomePage();
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test(groups = {"regression", "p1"})
    public void testLogin3() {
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.navigateToHomePage();
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test(groups = {"smoke"})
    public void testLogin4() {
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.navigateToHomePage();
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test(groups = {"smoke"})
    public void testLogin5() {
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.navigateToHomePage();
        loginPage.login("standard_user", "secret_sauce");
    }
}
