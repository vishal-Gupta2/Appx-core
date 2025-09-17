package Appium.practice;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.google.common.collect.ImmutableMap;



public class Endtoend extends Configuration{
	


//	private static final AndroidDriver AndroidDriver = null;
	//private AndroidDriver driver;
	
	
    @BeforeMethod
	public void StartActivity() throws IOException, InterruptedException {
		ProcessBuilder processBuilder = new ProcessBuilder("adb", "root");
        Process process = processBuilder.start();
        process.waitFor();
		((JavascriptExecutor) driver).executeScript("mobile: startActivity", ImmutableMap.of(
			    "intent","com.appx.dev/com.appx.core.activity.SplashActivity"));	
	}

	@Test(dataProvider="getData")
	public void A(HashMap<String,String> input) {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		LoginPage login = new LoginPage(driver);
		login.allowPermission();
		Homepage home = login.login(input.get("emailId"), input.get("password"));
		System.out.println("login successfull");	
		
	}
	
	@Test (dataProvider="getData")
	public void c(HashMap<String,String> input) throws InterruptedException {
		Thread.sleep(10000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		LoginPage login = new LoginPage(driver);
//		Homepage home = login.login(input.get("emailId"), input.get("password"));
//		System.out.println("login successfull");	
		Homepage home = new Homepage(driver);
		home.close();
		MyCoursePage myCourse  = home.myCourse();
		System.out.println("my course opened");
	}
	
//	@Test 
//	public void openChat() {
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		Homepage home = new Homepage(AndroidDriver);
//		//home.close();
//		ChatPage chat = new ChatPage(driver);
//		chat.openChat();
//		chat.sendChat();
//		System.out.println("chat sent");
//	}
//	
//	@Test 
//	public void watchVideo() {
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		Homepage home = new Homepage(AndroidDriver);
//		//home.close();
//		MyCoursePage myCourse  = home.myCourse();
//		myCourse.watchVideo();	
//		System.out.println("video played");
//	}
	
	@DataProvider
	public Object[][] getData() throws IOException {
		//System.getProperty("user.dir")+"\\Resources\\data.json"
		List<HashMap<String,String>> data = getdata(System.getProperty("user.dir")+"\\Resources\\data.json");
		//return new Object[][] {{"Vishal Gupta","female","Bhutan","Jordan Lift Off"},{"tushar mittal","male","Argentina","Jordan Lift Off"}};	
		return new Object[][] {{data.get(0)}};
	}
}
