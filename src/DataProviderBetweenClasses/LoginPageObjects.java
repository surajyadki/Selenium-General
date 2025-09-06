package DataProviderBetweenClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageObjects {
	// Declaration
	@FindBy(id = "email")
	private WebElement usn;
	@FindBy(id = "pass")
	private WebElement psw;
	@FindBy(name = "login")
	private WebElement loginbtn;

	// initialization

	LoginPageObjects(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// Utilization

	public void entUsn(String usr) {
		usn.sendKeys(usr);
	}

	public void entPsw(String pass) {
		psw.sendKeys(pass);
	}

	public void clickLogin() {
		loginbtn.click();
	}
}
