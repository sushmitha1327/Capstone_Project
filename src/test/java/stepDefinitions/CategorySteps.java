package stepDefinitions;

import org.testng.Assert;

import base.BaseClass;
import io.cucumber.java.en.*;
import pages.CategoryPage;
import pages.LoginPage;

public class CategorySteps extends BaseClass {
    LoginPage login;
    CategoryPage category;

//    @Given("user is logged in")
//    public void user_is_logged_in() {
//        initializeDriver();
//        driver.get("https://admin-demo.nopcommerce.com/login");
//        login = new LoginPage(driver);
//        category = new CategoryPage(driver);
//        login.enterUsername("admin@yourstore.com");
//        login.enterPassword("admin");
//        login.clickLogin();
//    }

    @When("user navigates to category section")
    public void user_navigates_to_category_section() {
        category.goToCategorySection();
    }

    @When("adds a new category with name {string}")
    public void adds_a_new_category_with_name(String name) {
        category.addNewCategory(name);
    }

    @Then("category should be added successfully")
    public void category_should_be_added_successfully() {
        Assert.assertTrue(category.isCategoryAdded());
        quitDriver();
    }
}
