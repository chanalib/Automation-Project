package hw3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class InsuranceCalculatorPage extends BasePage {


    public InsuranceCalculatorPage(WebDriver driver) {
        super(driver);
    }

    public void enterBirthDate(String day, String month, String year) {
        new Select(driver.findElement(By.id("birthDay"))).selectByVisibleText(day);
        new Select(driver.findElement(By.id("birthMonth"))).selectByVisibleText(month);
        new Select(driver.findElement(By.id("birthYear"))).selectByVisibleText(year);
    }

    public void clickContinue() {
        driver.findElement(By.id("continueButton")).click();
    }

    public void selectDisabilityPension(String option) {
        if (option.equals("לא")) {
            driver.findElement(By.id("disabilityNo")).click();
        } else {
            driver.findElement(By.id("disabilityYes")).click();
        }
    }
}
