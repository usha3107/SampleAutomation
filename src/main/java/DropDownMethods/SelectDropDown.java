package DropDownMethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDown {

	public static void main(String[] args) throws InterruptedException{
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
	    Thread.sleep(3000);
	    Select course = new Select(driver.findElement(By.xpath("//select[@id='country']")));
	    Thread.sleep(3000);
	    course.selectByVisibleText("France"); // select by visible text
	    Thread.sleep(3000);
        course.selectByValue("japan"); // select by value
        Thread.sleep(3000);
        course.selectByIndex(2); // select by index
        Thread.sleep(3000);
        List<WebElement> options = course.getOptions();
        System.out.println(options.size());
        for(WebElement option : options) {
        	System.out.println(option.getText());
        }
        driver.quit();



	}

}
// for Select dropDown  we use - selectByVisibleText , selectByValue , selectByIndex
//getOptions() - returns all the options from the drop down as a webElement
// also there are other types of drop downs - bootstrap drop down , hidden drop down , auto suggestion drop down