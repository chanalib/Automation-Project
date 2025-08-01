package tests;

import base.BaseTest;
import managers.ReportManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BtlBasePage;
import pages.BranchesPage;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class BranchesTest extends BaseTest {

    @Test
    public void testBranchesPage() {
        ReportManager.createTest("בדיקת דף סניפים");

        BtlBasePage basePage = new BtlBasePage(driver);
        BranchesPage branchesPage = basePage.goToBranches();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(branchesPage.getBranchDetailsContainer()));

        assertTrue(branchesPage.hasBranchDetails(), "לא מופיעים פרטי הסניף");
    }
}
