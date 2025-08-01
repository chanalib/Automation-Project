package hw3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BtlBasePage {
    private WebDriver driver;

    public HomePage(WebDriver driver) {
        super(driver);
        this.driver = driver; // הוספת שורה זו תפתור את הבעיה
    }

    public void navigateToMainMenu(String menuName) {
        driver.findElement(By.linkText(menuName)).click();
    }

    public void navigateToSubMenu(String subMenuName) {
        driver.findElement(By.linkText(subMenuName)).click();
    }

    public void clickOnLink(String linkText) {
        driver.findElement(By.linkText(linkText)).click();
    }
}


