package stepDefinitions;

import base.BaseClass;
import io.cucumber.java.en.*;
import junit.framework.Assert;
import pages.LoginPage;

public class LoginSteps extends BaseClass {
	LoginPage login;

	@Given("user is on login page")
	public void user_is_on_login_page() {
		initializeDriver();
		driver.get("https://admin-demo.nopcommerce.com/login");
		login = new LoginPage(driver);
	}
	
	@When("user enters valid username and password")
	public void user_enters_valid_username_and_password() {
		login.enterUsername("admin@yourstore.com");
		login.enterPassword("admin");
	}
	
	@When("clicks on login button")
	public void clicks_on_login_button() {
		login.clickLogin();
	}
	
	@Then("user should be redirected to dashboard")
	public void user_should_be_redirected_to_dashboard() {
		Assert.assertTrue(driver.getTitle().contains("Dashboard"));
		quitDriver();
	}

}
