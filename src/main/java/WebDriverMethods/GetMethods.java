package WebDriverMethods;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) throws InterruptedException{
		// access these commands through web page
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); // to launch the url application
		Thread.sleep(5000);
		System.out.println(driver.getTitle());// returns the title of the page
		System.out.println(driver.getCurrentUrl()); // returns the url of the page
		System.out.println(driver.getPageSource());// returns source code of the page
		String windowid = driver.getWindowHandle();
		System.out.println("Window ID:"+ windowid);// returns id of the single browser window
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();//this will open new page
		Set<String> windowids = driver.getWindowHandles(); // returns ids of multiple browser windows
		System.out.println(windowids);
		driver.close();
		driver.quit(); // browser methods
		

	}

}
