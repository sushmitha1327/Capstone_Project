package pages;

import org.testng.Assert;

import base.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class LogoutPage extends BaseClass {
    LoginPage login;
    DashBoardPage dashboard;

    @Given("user is logged in")
    public void user_is_logged_in() {
        initializeDriver();
        driver.get("https://admin-demo.nopcommerce.com/login");
        login = new LoginPage(driver);
        dashboard = new DashBoardPage(driver);
        login.enterUsername("admin@yourstore.com");
        login.enterPassword("admin");
        login.clickLogin();
    }

    @When("user clicks on logout button")
    public void user_clicks_on_logout_button() {
        dashboard.clickLogout();
    }

    @Then("user should be redirected to login page")
    public void user_should_be_redirected_to_login_page() {
        Assert.assertTrue(driver.getTitle().contains("Login"));
        quitDriver();
    }
}
