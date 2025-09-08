package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.*;
import pages.SearchCustomerPage;

public class SearchCustomerSteps {
	WebDriver driver = new ChromeDriver();
    SearchCustomerPage searchCust = new SearchCustomerPage(driver);

    @When("Enter Customer Email in search section")
    public void enter_customer_email_in_search_section() {
        searchCust.enterEmailForSearch("brenda_lindgren@nopCommerce.com");
    }

    @When("Enter Customer First Name in search section")
    public void enter_customer_first_name_in_search_section() {
        searchCust.enterFirstNameForSearch("Brenda");
    }

    @When("Enter Customer Last Name in search section")
    public void enter_customer_last_name_in_search_section() {
        searchCust.enterLastNameForSearch("Lindgren");
    }

    @When("Click on search button")
    public void click_on_search_button() {
        searchCust.clickSearchBtn();
    }

    @Then("User should found desired Email in search result table")
    public void user_should_found_desired_email_in_search_result_table() throws InterruptedException {
        Thread.sleep(3000);
        String actual = searchCust.searchedCustomerByEmail();
        Assert.assertEquals("brenda_lindgren@nopCommerce.com", actual);
    }

    @Then("User should found desired Name in search result table")
    public void user_should_found_desired_name_in_search_result_table() throws InterruptedException {
        Thread.sleep(3000);
        String actual = searchCust.searchedCustomerByName();
        Assert.assertEquals("Brenda Lindgren", actual);
    }
}
