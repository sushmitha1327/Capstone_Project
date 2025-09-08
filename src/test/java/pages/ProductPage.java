package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebDriver;

public class ProductPage {
	 WebDriver driver;

	    By catalogMenu = By.xpath("//a[@href='#']//p[contains(text(),'Catalog')]");
	    By productsSubMenu = By.xpath("//a[@href='/Admin/Product/List']//p[contains(text(),'Products')]");
	    By addNewButton = By.xpath("//a[@class='btn btn-primary']");
	    By productNameField = By.id("Name");
	    By saveButton = By.name("save");
	    By successMessage = By.xpath("//div[contains(@class,'alert-success')]");

	    public ProductPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void goToProductSection() {
	        driver.findElement(catalogMenu).click();
	        driver.findElement(productsSubMenu).click();
	    }

	    public void addNewProduct(String name) {
	        driver.findElement(addNewButton).click();
	        driver.findElement(productNameField).sendKeys(name);
	        driver.findElement(saveButton).click();
	    }

	    public boolean isProductAdded() {
	        return driver.findElement(successMessage).getText().contains("The new product has been added successfully.");
	    }
}
