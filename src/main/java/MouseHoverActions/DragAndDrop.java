package MouseHoverActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/droppable");
        driver.manage().window().maximize();

        // Locate source element
        WebElement source = driver.findElement(By.id("draggable"));

        // Locate destination element
        WebElement destination = driver.findElement(By.id("droppable"));

        
        Actions act = new Actions(driver);

        act.dragAndDrop(source, destination).perform();

    }
}