package stepDefinitions;

import base.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import pages.AddCustomerPage;
import pages.LoginPage;

public class Hooks extends BaseClass {
	
	public LoginPage login;
    public AddCustomerPage customer;
    
	@Before
	public void setup() {
		initializeDriver();
		login = new LoginPage(BaseClass.driver);
        customer = new AddCustomerPage(BaseClass.driver);
	}

	
	
	@After
	public void tearDown() {
		quitDriver();
	}
}
