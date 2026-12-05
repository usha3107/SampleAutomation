package WebDriverMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) {
		// conditional methods - access these commands through web element
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/");
		driver.manage().window().maximize();
		//isDisplayed - checks whether the element is displayed or not(logos , labels)
		WebElement logo = driver.findElement(By.id("Header1_headerimg"));
		System.out.println(logo.isDisplayed());
		//isEnabled - checks whether the radio button search buttons are enabled or disabled especially operational element
		boolean status = driver.findElement(By.id("BlogArchive1_ArchiveMenu")).isEnabled();
        System.out.println(status);
        //isSelected - we check the element is selected or not ( radio buttons , dropdown )
        WebElement tutorials = driver.findElement(By.linkText("Tutorials"));
        WebElement eclipse = driver.findElement(By.linkText("Eclipse"));
        System.out.println(tutorials.isSelected());
        tutorials.click();
        
	}

}
