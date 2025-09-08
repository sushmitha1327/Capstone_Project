package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddCustomerPage {
	WebDriver driver;

    By dashboardTitle = By.xpath("//h1[contains(text(),'Dashboard')]");
    By customerMenu = By.xpath("//a[@href='#']//p[contains(text(),'Customers')]");
    By customerMenuItem = By.xpath("//a[@href='/Admin/Customer/List']//p[contains(text(),'Customers')]");
    By addNewButton = By.xpath("//a[@class='btn btn-primary']");

    By emailField = By.id("Email");
    By passwordField = By.id("Password");
    By firstNameField = By.id("FirstName");
    By lastNameField = By.id("LastName");
    By genderMale = By.id("Gender_Male");
    By dobField = By.id("DateOfBirth");
    By companyName = By.id("Company");
    By taxExempt = By.id("IsTaxExempt");
    By adminComment = By.id("AdminComment");
    By saveButton = By.name("save");
    By successMessage = By.xpath("//div[contains(@class,'alert-success')]");

    public AddCustomerPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getDashboardPageTitle() {
        return driver.getTitle();
    }

    public void clickOnCustomerMenu() {
        driver.findElement(customerMenu).click();
    }

    public void clickOnCustomerMenuItem() {
        driver.findElement(customerMenuItem).click();
    }

    public void clickOnAddNewButton() {
        driver.findElement(addNewButton).click();
    }

    public String getAddNewCustPageTitle() {
        return driver.getTitle();
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void enterFirstName(String firstName) {
        driver.findElement(firstNameField).sendKeys(firstName);
    }

    public void enterlastName(String lastName) {
        driver.findElement(lastNameField).sendKeys(lastName);
    }

    public void selectGender() {
        driver.findElement(genderMale).click();
    }

    public void enterDOB(String dob) {
        driver.findElement(dobField).sendKeys(dob);
    }

    public void enterCompanyName(String company) {
        driver.findElement(companyName).sendKeys(company);
    }

    public void selectTaxExempt() {
        driver.findElement(taxExempt).click();
    }

    public void enterAdminComment(String comment) {
        driver.findElement(adminComment).sendKeys(comment);
    }

    public void clickSaveButton() {
        driver.findElement(saveButton).click();
    }

    public String getSuccessMessage() {
        return driver.findElement(successMessage).getText();
    }
}
