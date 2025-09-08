package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	WebDriver driver;


	By usernameField = By.id("Email");
	By passwordField = By.id("Password");
	By loginButton = By.xpath("//button[contains(text(),'Log in')]");


	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}


	public void enterUsername(String username) {
		driver.findElement(usernameField).clear();
		driver.findElement(usernameField).sendKeys(username);
	}


	public void enterPassword(String password) {
		driver.findElement(passwordField).clear();
		driver.findElement(passwordField).sendKeys(password);
	}


	public void clickLogin() {
		driver.findElement(loginButton).click();
	}
}
