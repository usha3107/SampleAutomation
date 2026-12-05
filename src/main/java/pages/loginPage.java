package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginPage {

    WebDriver driver;

    public loginPage(WebDriver driver) {
        this.driver = driver;
    }

    By usernameee = By.xpath("//input[@id='user-name']");
    By password = By.xpath("//input[@id='password']");
    By loginButton = By.xpath("//input[@id='login-button']");
    By cart = By.className("shopping_cart_link");

    public void userName(String username) throws InterruptedException{
        driver.findElement(usernameee).sendKeys(username);
        Thread.sleep(3000);
    }

    public void passWord(String password) throws InterruptedException{
        driver.findElement(this.password).sendKeys(password);
        Thread.sleep(3000);
    }

    public void loginClick() throws InterruptedException{
        driver.findElement(loginButton).click();
        Thread.sleep(3000);
    }
    public void cartClick() {
    	driver.findElement(cart).click();
    }
    public void getPageTitle() {
        System.out.println(driver.getTitle());
    }


    public void print(){
        System.out.println("Printing in LoginPage");
    }
}




