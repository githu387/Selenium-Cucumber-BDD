package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{

    WebDriver driver;

    public LoginPage(WebDriver driver) 
    {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "user-name") private WebElement username;

    @FindBy(id = "password") private WebElement password;

    @FindBy(id = "login-button") private WebElement btnLogin;
    @FindBy(xpath="//h3[@data-test='error']")private WebElement error;
    
    
    public void clickbutton()
    {
    	btnLogin.click();
    }

    public void login(String user, String pass) 
    {
        username.sendKeys(user);
        password.sendKeys(pass);
        btnLogin.click();
    }
    public String errormassage()
    {
    	return error.getText();
    }
}