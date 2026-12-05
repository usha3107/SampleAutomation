package WebDriverMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WaitMethods {

	public static void main(String[] args) {
		// Implicit wait advantages
		// we can write single time
		// it will not wait for max time if the element is available
		//applicable for all elements
	  //easy to use
		// dis - if the time is not sufficient then we will get exception
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); // implicit statement applicable to all the statements , if element is available it doesnot wait for 5 sec it jumps faster
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@placeholder= 'Username']")).sendKeys("Admin");
		driver.close();
		// explicit wait
		
		

	}

}
