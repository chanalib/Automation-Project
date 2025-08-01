package hw1;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SauceDemoLoginTest {
    public static void main(String[] args) {
        String siteUrl = "https://www.saucedemo.com/";

        // בדיקה באמצעות Chrome
        WebDriverManager.chromedriver().setup();
        WebDriver chromeDriver = new ChromeDriver();
        chromeDriver.get(siteUrl);
        chromeDriver.quit();

        // בדיקה באמצעות Firefox
        WebDriverManager.firefoxdriver().setup();
        WebDriver firefoxDriver = new FirefoxDriver();
        firefoxDriver.get(siteUrl);
       firefoxDriver.quit();

        // בדיקה באמצעות Edge
        WebDriverManager.edgedriver().setup();
        WebDriver edgeDriver = new EdgeDriver();
        edgeDriver.get(siteUrl);
        edgeDriver.quit();
    }
}
