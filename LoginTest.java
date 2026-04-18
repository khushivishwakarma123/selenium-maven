package userlogin;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Open Website
        driver.get("https://the-internet.herokuapp.com/login");
        System.out.println("Website Opened");

        Thread.sleep(5000);

        driver.findElement(By.id("username"))
              .sendKeys("tomsmith");

        driver.findElement(By.id("password"))
              .sendKeys("SuperSecretPassword!");

        driver.findElement(By.cssSelector("button[type='submit']"))
              .click();

        Thread.sleep(5000);

        String currentURL = driver.getCurrentUrl();

        if (currentURL.contains("secure")) {
            System.out.println("LOGIN TEST PASS");
        } else {
            System.out.println("LOGIN TEST FAIL");
        }

        driver.quit();
    }
}