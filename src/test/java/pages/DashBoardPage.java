package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashBoardPage {
	 WebDriver driver;

	    By logoutButton = By.xpath("//a[text()='Logout']");

	    public DashBoardPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void clickLogout() {
	        driver.findElement(logoutButton).click();
	    }
}
