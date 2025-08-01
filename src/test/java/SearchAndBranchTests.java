import hw3.BranchesPage;
import hw3.HomePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class SearchAndBranchTests {

    private WebDriver driver;
    private HomePage homePage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.btl.gov.il/");
        homePage = new HomePage(driver);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void searchTest() {
        homePage.search("חישוב סכום דמי לידה ליום");

        Assertions.assertTrue(
                driver.getPageSource().contains("תוצאות חיפוש עבור חישוב סכום דמי לידה ליום"),
                "הכותרת לא מופיעה בתוצאת החיפוש"
        );
    }

    @Test
    public void branchesTest() {
        BranchesPage branchesPage = homePage.goToBranchesPage();

        Assertions.assertTrue(
                branchesPage.isPageLoaded(),
                "דף הסניפים לא נטען כראוי"
        );
    }

    @Test
    public void branchDetailsTest() {
        BranchesPage branchesPage = homePage.goToBranchesPage();
        branchesPage.clickFirstBranch();

        Assertions.assertTrue(driver.getPageSource().contains("כתובת"));
        Assertions.assertTrue(driver.getPageSource().contains("קבלת קהל"));
        Assertions.assertTrue(driver.getPageSource().contains("מענה טלפוני"));
    }
}