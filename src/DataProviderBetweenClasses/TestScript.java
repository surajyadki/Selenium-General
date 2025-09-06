package DataProviderBetweenClasses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class TestScript extends GenericScript {
	@Test(dataProvider = "excelData", dataProviderClass = DataSupplier.class)
	public void login(String usn, String psw) throws InterruptedException {
		LoginPageObjects lgn=new LoginPageObjects(driver);
		lgn.entUsn(usn);
		lgn.entPsw(psw);
		lgn.clickLogin();
	}

}
