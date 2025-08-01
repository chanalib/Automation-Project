import hw3.BasePage;
import hw3.HomePage;
import hw3.InsuranceCalculatorPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import java.time.Duration;

public class YeshivaStudentInsuranceTest {

    private HomePage homePage;
    private WebDriver driver;
    private InsuranceCalculatorPage calculatorPage;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get("https://www.btl.gov.il/");
        homePage = new HomePage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void calculateYeshivaStudentInsurance() {
        // שלב 1: בדיקה שהעמוד נטען בהצלחה
        wait.until(ExpectedConditions.titleContains("המוסד לביטוח לאומי"));

        // ניווט לדף "דמי ביטוח"
        homePage.navigateToMainMenu("דמי ביטוח");

        // המתנה לטעינת התפריט המשני
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("דמי ביטוח לאומי")));

        // ניווט לתת-תפריט "דמי ביטוח לאומי"
        homePage.navigateToSubMenu("דמי ביטוח לאומי");

        // בדיקה: כותרת הדף היא "דמי ביטוח לאומי"
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(), 'דמי ביטוח לאומי')]")));
        Assertions.assertTrue(driver.getPageSource().contains("דמי ביטוח לאומי"),
                "כותרת הדף אינה 'דמי ביטוח לאומי'");

        // שלב 2: כניסה למחשבון
        // חיפוש מדויק יותר של הקישור למחשבון
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(), 'מחשבון לחישוב דמי ביטוח')]")));
        homePage.clickOnLink("מחשבון לחישוב דמי ביטוח");

        calculatorPage = new InsuranceCalculatorPage(driver);

        // בדיקה: כותרת הדף היא "חישוב דמי ביטוח עבור עצמאי, תלמיד, שוהה בחוץ לארץ ומי שלא עובד"
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(text(), 'חישוב דמי ביטוח עבור עצמאי, תלמיד')]")));
        Assertions.assertTrue(driver.getPageSource().contains("חישוב דמי ביטוח עבור עצמאי, תלמיד"),
                "כותרת הדף אינה תואמת");

//        // שלב 3: בחירת סוג מבוטח - תלמיד ישיבה
//        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[contains(text(), 'תלמיד ישיבה')]")));
//        calculatorPage.selectInsuredType("תלמיד ישיבה");

        // הזנת תאריך לידה
        wait.until(ExpectedConditions.elementToBeClickable(By.id("BirthDateDay")));
        calculatorPage.enterBirthDate("01", "11", "2006");
        calculatorPage.clickContinue();

        // בדיקה: הגעה לשלב בחירת קצבת נכות
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[contains(text(), 'האם אתה מקבל קצבת נכות')]")));
        Assertions.assertTrue(driver.getPageSource().contains("האם אתה מקבל קצבת נכות"),
                "לא הגעת לשלב השני של המחשבון");

        // שלב 4: בחירת "לא" בקצבת נכות
        calculatorPage.selectDisabilityPension("לא");
        calculatorPage.clickContinue();

//        // שלב 5: בחירת הכנסה חודשית ממוצעת (אם נדרש)
//        if (driver.getPageSource().contains("הכנסה חודשית ממוצעת")) {
//            calculatorPage.enterMonthlyIncome("0");
//            calculatorPage.clickContinue();
//        }

        // בדיקה: הגעה לשלב הסיום
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(), 'סיכום החישוב')]")));
        Assertions.assertTrue(driver.getPageSource().contains("סיכום החישוב"),
                "לא הגעת לשלב הסיום של המחשבון");

        // בדיקה: תוצאות החישוב - שימוש בסלקטורים מדויקים יותר
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(text(), 'דמי ביטוח לאומי') and contains(text(), 'ש\"ח')]")));

        Assertions.assertTrue(driver.findElement(
                By.xpath("//div[contains(text(), 'דמי ביטוח לאומי') and contains(text(), 'ש\"ח')]")).isDisplayed(),
                "דמי ביטוח לאומי לא מוצגים כראוי");

        Assertions.assertTrue(driver.findElement(
                By.xpath("//div[contains(text(), 'דמי ביטוח בריאות') and contains(text(), 'ש\"ח')]")).isDisplayed(),
                "דמי ביטוח בריאות לא מוצגים כראוי");

        Assertions.assertTrue(driver.findElement(
                By.xpath("//div[contains(text(), 'סך הכל דמי ביטוח לחודש') and contains(text(), 'ש\"ח')]")).isDisplayed(),
                "סך הכל דמי ביטוח לחודש לא מוצג כראוי");
    }
}