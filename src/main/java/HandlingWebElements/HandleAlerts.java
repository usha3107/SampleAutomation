package HandlingWebElements;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		// normal alert
		driver.findElement(By.xpath("//button[normalize-space()= 'Click for JS Alert']")).click();
		driver.switchTo().alert().accept(); // it opens and shows alert and automatically closes
		// conformation alert - ok and cancel
		driver.findElement(By.xpath("//button[normalize-space() = 'Click for JS Confirm']")).click();
        Thread.sleep(3000);
        driver.switchTo().alert().accept(); // close alert using OK button
        driver.switchTo().alert().dismiss(); // close alert using Cancel button
        // prompt alert - it haves input box to write something
        driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
        Alert myalert = driver.switchTo().alert();
        myalert.sendKeys("Welcome");
        myalert.accept();
	}

}
