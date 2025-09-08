package stepDefinitions;

import org.testng.Assert;

import base.BaseClass;
import io.cucumber.java.en.*;
import pages.LoginPage;
import pages.ProductPage;

public class ProductSteps extends BaseClass {
    LoginPage login;
    ProductPage product;

//    @Given("user is logged in")
//    public void user_is_logged_in() {
//        initializeDriver();
//        driver.get("https://admin-demo.nopcommerce.com/login");
//        login = new LoginPage(driver);
//        product = new ProductPage(driver);
//        login.enterUsername("admin@yourstore.com");
//        login.enterPassword("admin");
//        login.clickLogin();
//    }

    @When("user navigates to product section")
    public void user_navigates_to_product_section() {
        product.goToProductSection();
    }

    @When("adds a new product with name {string}")
    public void adds_a_new_product_with_name(String name) {
        product.addNewProduct(name);
    }

    @Then("product should be added successfully")
    public void product_should_be_added_successfully() {
        Assert.assertTrue(product.isProductAdded());
        quitDriver();
    }
}
