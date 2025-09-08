package stepDefinitions;

import org.testng.Assert;

import base.BaseClass;
import io.cucumber.java.en.*;
import pages.LoginPage;
import pages.OrderPage;

public class OrderSteps extends BaseClass {
    LoginPage login;
    OrderPage order;

//    @Given("user is logged in")
//    public void user_is_logged_in() {
//        initializeDriver();
//        driver.get("https://admin-demo.nopcommerce.com/login");
//        login = new LoginPage(driver);
//        order = new OrderPage(driver);
//        login.enterUsername("admin@yourstore.com");
//        login.enterPassword("admin");
//        login.clickLogin();
//    }

    @When("user navigates to orders section")
    public void user_navigates_to_orders_section() {
        order.goToOrdersSection();
    }

    @Then("order list should be displayed")
    public void order_list_should_be_displayed() {
        Assert.assertTrue(order.isOrderListDisplayed());
        quitDriver();
    }
}
