package stepDefinitions;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utilities.DriverFactory;

public class LoginSteps 
{

    LoginPage loginPage;

    @Given("user launches application")
    public void user_launches_application() 
    {
    	System.out.println("Thread ID: "+Thread.currentThread().getId());
        loginPage =new LoginPage(DriverFactory.getDriver());
    }

    @When("user enters valid username and password")
    public void user_enters_valid_username_and_password() 
    {
        loginPage.login("standard_user","secret_sauce");
    }

    @Then("user should login successfully")
    public void user_should_login_successfully() 
    {
    	String actURL=DriverFactory.getDriver().getCurrentUrl();
    	String expURL="https://www.saucedemo.com/inventory.html";
    	assertEquals(actURL,expURL,"Login Successful");
    	System.out.println("Login Successful");
    }
    @When("user enters invalid username and password")
    public void user_enters_invalid_username_and_password()
    {
    	loginPage.login("dhanaji", "Dhanaji@1234");
    }
    @Then("user should get validation massage")
    public void user_should_get_validation_massage()
    {
    	String Acterrortext=loginPage.errormassage();
    	String Experrortext="Epic sadface: Username and password do not match any user in this service";
    	Assert.assertEquals(Acterrortext, Experrortext);
    }
    @When("user enters invalid username and valid password")
    public void user_enters_invalid_username_and_valid_password()
    {
    	loginPage.login("dhanajiuser", "secret_sauce");
    }
    @Then("user should get invalid username massage")
    public void user_should_get_invalid_username_massage()
    {
    	String acterror=loginPage.errormassage();
    	String experror="Epic sadface: Username and password do not match any user in this service";
    	Assert.assertEquals(acterror, experror);
    }
    @When("user enters valid username and invalid password")
    public void user_enters_valid_username_and_invalid_password()
    {
    	loginPage.login("standard_user", "test@123");
    }
    @Then("user should get invalid password massage")
    public void user_should_get_invalid_password_massage()
    {
    	String Actualerror=loginPage.errormassage();
    	String Expecerroe="Epic sadface: Username and password do not match any user in this service";
        Assert.assertEquals(Actualerror, Expecerroe);
    }
    @When("user keep blank username and password field")
    public void user_keep_blank_username_and_password_field()
    {
    	loginPage.clickbutton();
    }
    @Then("user should get invalid username and password massage")
    public void user_should_get_invalid_username_and_password_massage()
    {
    	String Acterror=loginPage.errormassage();
    	String Experror="Epic sadface: Username is required";
    	Assert.assertEquals(Acterror, Experror);
    }

}