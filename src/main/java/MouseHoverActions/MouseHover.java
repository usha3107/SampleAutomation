//MOUSE ACTIONS - mouse hover, right click, left click, drag and drop
package MouseHoverActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/hovers");
		driver.manage().window().maximize();
		WebElement image = driver.findElement(By.xpath("//div[@class='figure'])[1]"));
		Actions act = new Actions(driver);
		act.moveToElement(image).build().perform();

	}

}
// Mouse hover - moveToElement(element)
// we use Actions - it is a predefined class provided in selenium
// build - create an action
// perform() - complete an action
