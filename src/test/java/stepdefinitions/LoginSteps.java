package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.*;
import pages.LoginPage;

public class LoginSteps {

    WebDriver driver;
    LoginPage loginPage;

    @Given("I launch the browser")
    public void i_launch_the_browser() {
        driver = new ChromeDriver();
        loginPage = new LoginPage(driver);
        driver.manage().window().maximize();
    }

    @When("I open the login page")
    public void i_open_the_login_page() {
        loginPage.openLoginPage();
    }

    @When("I enter username {string} and password {string}")
    public void i_enter_username_and_password(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("I click the login button")
    public void i_click_the_login_button() {
        loginPage.clickLogin();
    }

    @Then("I should be navigated to the home page")
    public void i_should_be_navigated_to_the_home_page() {
    	boolean isDashboardVisible = loginPage.isDashboardVisible();
        Assert.assertTrue(isDashboardVisible, "Dashboard is not visible!");
        driver.quit();
    }
}
