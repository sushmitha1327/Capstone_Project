package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ReportPage {
	WebDriver driver;

    By reportsMenu = By.xpath("//a[@href='#']//p[contains(text(),'Reports')]");
    By salesReportSubMenu = By.xpath("//a[@href='/Admin/Report/SalesSummary']//p[contains(text(),'Sales summary report')]");
    By reportHeader = By.xpath("//h1[contains(text(),'Sales summary report')]");

    public ReportPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToReportsSection() {
        driver.findElement(reportsMenu).click();
        driver.findElement(salesReportSubMenu).click();
    }

    public boolean isSalesReportAvailable() {
        return driver.findElement(reportHeader).isDisplayed();
    }
}
