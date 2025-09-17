package Appium.practice;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import Android.utils.AndroidAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class Homepage extends AndroidAction {

	AndroidDriver driver;
	public Homepage(AndroidDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}
	
	@AndroidFindBy(id = "com.appx.dev:id/close")
	private WebElement closePopUp;
	
	@AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id=\"com.appx.dev:id/navigation_bar_item_icon_view\"])[2]")
	private WebElement myCourse;
	
	
	public void close() {
		closePopUp.click();

	}
	
	public MyCoursePage myCourse() {
		myCourse.click();
		return new MyCoursePage(driver);
	}
	
	
}
