package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchCustomerPage {
	WebDriver driver;

    By emailSearch = By.id("SearchEmail");
    By firstNameSearch = By.id("SearchFirstName");
    By lastNameSearch = By.id("SearchLastName");
    By searchButton = By.id("search-customers");
    By resultTable = By.xpath("//table[@id='customers-grid']//tbody/tr/td[2]");

    public SearchCustomerPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterEmailForSearch(String email) {
        driver.findElement(emailSearch).sendKeys(email);
    }

    public void enterFirstNameForSearch(String firstName) {
        driver.findElement(firstNameSearch).sendKeys(firstName);
    }

    public void enterLastNameForSearch(String lastName) {
        driver.findElement(lastNameSearch).sendKeys(lastName);
    }

    public void clickSearchBtn() {
        driver.findElement(searchButton).click();
    }

    public String searchedCustomerByEmail() {
        return driver.findElement(resultTable).getText();
    }

    public String searchedCustomerByName() {
        return driver.findElement(resultTable).getText();
    }
}
