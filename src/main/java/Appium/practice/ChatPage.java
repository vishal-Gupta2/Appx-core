package Appium.practice;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ChatPage {

	AndroidDriver driver;
	public ChatPage(AndroidDriver driver) {
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}
	
	@AndroidFindBy(id="(//android.widget.ImageView[@resource-id='com.appx.dev:id/navigation_bar_item_icon_view'])[3]")
	private WebElement chat;
	
	@AndroidFindBy(id="com.appx.dev:id/messageInput")
	private WebElement input;
	
	@AndroidFindBy(id="com.appx.dev:id/messageSendButton")
	private WebElement send;
	
	public void  openChat() {
		chat.click();
		send.click();
	}
	
	public void sendChat() {
		input.sendKeys("hey");
		
	}
	
	
	
//	public void startActivity() throws IOException, InterruptedException {
//		ProcessBuilder processBuilder = new ProcessBuilder("adb", "root");
//        Process process = processBuilder.start();
//        process.waitFor();
//		((JavascriptExecutor) driver).executeScript("mobile: startActivity", ImmutableMap.of(
//			    "intent","com.androidsample.generalstore/com.androidsample.generalstore.MainActivity"));
//		
//	}
	
}
