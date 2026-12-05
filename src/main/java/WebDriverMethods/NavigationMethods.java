package WebDriverMethods;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationMethods {

	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
        driver.navigate().to("https://google.com/");
        Thread.sleep(3000);
        // driver.get - accepts URL only in the string format
        //driver.navigate - accepts URL in string format and URL format that means object format
//        URL myurl = new URL("https://google.com/");
//        driver.navigate().to(myurl); // these are mostly used in java they convert string to object 
        driver.navigate().to("https://github.com");
        driver.navigate().back();
        Thread.sleep(3000);
        System.out.println(driver.getCurrentUrl());
        driver.navigate().forward();
        Thread.sleep(3000);
        System.out.println(driver.getCurrentUrl());
        driver.navigate().refresh();
	}

}
