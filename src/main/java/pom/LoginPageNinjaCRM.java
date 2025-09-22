package pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPageNinjaCRM 
{
    @FindBy(id = "Username")
    private WebElement UN;
    
    @FindBy(id = "inputPassword")
    private WebElement PWD;
    
    @FindBy(xpath = "//button[text()=[text()='Sign In']")
    private WebElement SignInbtn;

	public WebElement getUN() {
		return UN;
	}

	public WebElement getPWD() {
		return PWD;
	}

	public WebElement getSignInbtn() {
		return SignInbtn;
	}
    
    
}
