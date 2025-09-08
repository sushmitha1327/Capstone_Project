package stepDefinitions;

import org.testng.Assert;

import base.BaseClass;
import io.cucumber.java.en.*;
import pages.LoginPage;
import pages.ReportPage;

public class ReportSteps extends BaseClass {
    LoginPage login;
    ReportPage report;

//    @Given("user is logged in")
//    public void user_is_logged_in() {
//        initializeDriver();
//        driver.get("https://admin-demo.nopcommerce.com/login");
//        login = new LoginPage(driver);
//        report = new ReportPage(driver);
//        login.enterUsername("admin@yourstore.com");
//        login.enterPassword("admin");
//        login.clickLogin();
//    }

    @When("user navigates to reports section")
    public void user_navigates_to_reports_section() {
        report.goToReportsSection();
    }

    @Then("sales report should be available")
    public void sales_report_should_be_available() {
        Assert.assertTrue(report.isSalesReportAvailable());
        quitDriver();
    }
}
