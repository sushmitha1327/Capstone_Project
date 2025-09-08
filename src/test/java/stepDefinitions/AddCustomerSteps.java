package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import base.BaseClass;
import io.cucumber.java.en.*;
import pages.AddCustomerPage;
import utils.Helper;

public class AddCustomerSteps extends BaseClass {
	
	WebDriver driver = new ChromeDriver();
    AddCustomerPage newCust = new AddCustomerPage(driver);

    @Then("User can view Dashboard")
    public void user_can_view_dashboard() {
        String actualTitle = newCust.getDashboardPageTitle();
        String expectedTitle = "Dashboard / nopCommerce administration";
        Assert.assertEquals(expectedTitle, actualTitle);
    }

    @When("User clicks on Customers menu")
    public void user_clicks_on_customers_menu() {
        newCust.clickOnCustomerMenu();
    }

    @When("Click on Customers Menu item")
    public void click_on_customers_menu_item() {
        newCust.clickOnCustomerMenuItem();
    }

    @When("Click on Add New button")
    public void click_on_add_new_button() {
        newCust.clickOnAddNewButton();
    }

    @Then("User can view Add A new Customer page")
    public void user_can_view_add_a_new_customer_page() {
        String actualTitle = newCust.getAddNewCustPageTitle();
        String expectedTitle = "Add a new customer / nopCommerce administration";
        Assert.assertEquals(expectedTitle, actualTitle);
    }

    @When("User enter Customer info")
    public void user_enter_customer_info() {
        newCust.enterEmail(Helper.generateEmailId() + "@nopcommerce.com");
        newCust.enterPassword("test");
        newCust.enterFirstName("QA");
        newCust.enterlastName("Automation");
        newCust.selectGender();
        newCust.enterDOB("9/27/2000");
        newCust.enterCompanyName("QA Studio");
        newCust.selectTaxExempt();
        newCust.enterAdminComment("Please consider me as a customer for services");
    }

    @When("Click on Save button")
    public void click_on_save_button() {
        newCust.clickSaveButton();
    }

    @Then("User can view confirmation message {string}")
    public void user_can_view_confirmation_message(String expSuccessMessage) {
        String actSuccessMessage = newCust.getSuccessMessage();
        Assert.assertTrue(actSuccessMessage.contains(expSuccessMessage));
    }
}
