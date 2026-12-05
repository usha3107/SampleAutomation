
 package tests;
import pages.loginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();

        loginPage lp = new loginPage(driver);



        lp.userName("standard_user");
        lp.passWord("secret_sauce");
        lp.loginClick();
        lp.cartClick();
        lp.getPageTitle();

//        lp.print();

        driver.quit();
    }
}