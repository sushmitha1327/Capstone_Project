package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderPage {
	  WebDriver driver;

	    By salesMenu = By.xpath("//a[@href='#']//p[contains(text(),'Sales')]");
	    By ordersSubMenu = By.xpath("//a[@href='/Admin/Order/List']//p[contains(text(),'Orders')]");
	    By orderTable = By.id("orders-grid");

	    public OrderPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void goToOrdersSection() {
	        driver.findElement(salesMenu).click();
	        driver.findElement(ordersSubMenu).click();
	    }

	    public boolean isOrderListDisplayed() {
	        return driver.findElement(orderTable).isDisplayed();
	    }
}
