package tests;

import base.BaseTest;
import managers.ReportManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BtlBasePage;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SearchTests extends BaseTest {

    @Test
    public void testMaternityPaymentSearch() {
        ReportManager.createTest("בדיקת חיפוש דמי לידה");

        BtlBasePage basePage = new BtlBasePage(driver);
        basePage.search("חישוב סכום דמי לידה ליום");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.titleContains("חישוב סכום דמי לידה"));

        String pageTitle = driver.getTitle();
        assertTrue(pageTitle.contains("חישוב סכום דמי לידה"), "הכותרת לא נכונה");
    }
}
