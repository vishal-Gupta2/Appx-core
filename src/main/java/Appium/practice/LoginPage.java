package Appium.practice;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import Android.utils.AndroidAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class LoginPage extends AndroidAction{
	
	AndroidDriver driver;
	public LoginPage(AndroidDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}

	@AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_button")
	private WebElement allow;
	
	@AndroidFindBy(id = "com.appx.dev:id/button1")
	private WebElement loginButton;
	
	@AndroidFindBy(id = "com.appx.dev:id/email")
	private WebElement emailField;
	
	@AndroidFindBy(id = "com.appx.dev:id/password")
	private WebElement passwordField;
	
	@AndroidFindBy(id = "com.appx.dev:id/button1")
	private WebElement userLogin;
	
	public void allowPermission() {
		allow.click();
	}
	
	public Homepage login(String emailId,String password) {
		
		loginButton.click();
		emailField.sendKeys(emailId);
		passwordField.sendKeys(password);
		userLogin.click();	
		return new Homepage(driver);
		
	}
}
