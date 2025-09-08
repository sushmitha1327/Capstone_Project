package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CategoryPage {
	WebDriver driver;

    By catalogMenu = By.xpath("//a[@href='#']//p[contains(text(),'Catalog')]");
    By categoriesSubMenu = By.xpath("//a[@href='/Admin/Category/List']//p[contains(text(),'Categories')]");
    By addNewButton = By.xpath("//a[@class='btn btn-primary']");
    By categoryNameField = By.id("Name");
    By saveButton = By.name("save");
    By successMessage = By.xpath("//div[contains(@class,'alert-success')]");

    public CategoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToCategorySection() {
        driver.findElement(catalogMenu).click();
        driver.findElement(categoriesSubMenu).click();
    }

    public void addNewCategory(String name) {
        driver.findElement(addNewButton).click();
        driver.findElement(categoryNameField).sendKeys(name);
        driver.findElement(saveButton).click();
    }

    public boolean isCategoryAdded() {
        return driver.findElement(successMessage).getText().contains("The new category has been added successfully.");
    }
}
