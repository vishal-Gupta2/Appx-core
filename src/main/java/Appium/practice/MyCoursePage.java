package Appium.practice;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import Android.utils.AndroidAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class MyCoursePage extends AndroidAction{

	AndroidDriver driver;
	public MyCoursePage(AndroidDriver driver) {
	
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}
	
	@AndroidFindBy(id="com.appx.dev:id/view_details")
	private WebElement viewCourse;
	
	@AndroidFindBy(id="com.appx.dev:id/imageView3")
	private WebElement subject;
	
	@AndroidFindBy(id ="com.appx.dev:id/textviewtopic")
	private WebElement topic;
	
	@AndroidFindBy (xpath = "(//android.widget.TextView[@text=\"Watch\"])[1]")
	private WebElement watchButton;
	
	public void watchVideo() {
		viewCourse.click();
		subject.click();
		topic.click();
		watchButton.click();
	}
	
}
