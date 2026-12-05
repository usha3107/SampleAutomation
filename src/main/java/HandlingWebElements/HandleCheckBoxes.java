package HandlingWebElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckBoxes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		//1)select specific checkbox
		driver.findElement(By.xpath("//input[@id='sunday']")).click();
        // 2) select all checkboxes
		List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		for(WebElement checkbox:checkboxes) {
			checkbox.click();
		// 3) select last 3 checkboxes	
			// formula - total number of checkboxes - how many checkboxes want to select = starting index
	    for(int i = 4;i<checkboxes.size();i++)
	    {
	    	checkboxes.get(i).click();
	    }
	    //4) select first 3 checkboxes
	    for(int i= 0;i<3;i++) {
	    	checkboxes.get(i).click();
	    }
		}
	}
}
