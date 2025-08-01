package hw2;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class JUNIT {

    private WebDriver driver;
    private WebDriverWait wait;
    private final String BASE_URL = "https://www.saucedemo.com";

    @BeforeEach
    void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void testMultiBrowsers() {
        WebDriverManager.chromedriver().setup();
        WebDriver chromeDriver = new ChromeDriver();
        chromeDriver.get(BASE_URL);
        chromeDriver.quit();

        WebDriverManager.firefoxdriver().setup();
        WebDriver firefoxDriver = new FirefoxDriver();
        firefoxDriver.get(BASE_URL);
        firefoxDriver.quit();

        WebDriverManager.edgedriver().setup();
        WebDriver edgeDriver = new EdgeDriver();
        edgeDriver.get(BASE_URL);
        edgeDriver.quit();
    }

    @Test
    void testLockedUserShowsError() {
        driver.get(BASE_URL);
        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.error-message-container")));
        WebElement errorMsg = driver.findElement(By.cssSelector("div.error-message-container"));
        assertTrue(errorMsg.getText().contains("locked out"), "Expected error message about locked user");
    }

    @Test
    void testRandomProductAddAndCartCount() {
        login();
        List<WebElement> addButtons = driver.findElements(By.xpath("//button[text()='Add to cart']"));
        Collections.shuffle(addButtons);

        for (int i = 0; i < 3; i++) {
            addButtons.get(i).click();
        }

        List<WebElement> removeButtons = driver.findElements(By.xpath("//button[text()='Remove']"));
        assertEquals(3, removeButtons.size(), "Expected 3 'Remove' buttons after adding 3 products");

        WebElement cartBadge = driver.findElement(By.className("shopping_cart_badge"));
        assertEquals("3", cartBadge.getText(), "Expected cart badge to show 3 items");
    }

    @Test
    void testPriceSortLowToHigh() {
        login();
        wait.until(ExpectedConditions.urlContains("inventory"));

        WebElement sortElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("select[data-test='product-sort-container']")));
        new Select(sortElement).selectByVisibleText("Price (low to high)");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_item_price")));

        List<WebElement> priceElements = driver.findElements(By.className("inventory_item_price"));
        List<Double> actualPrices = new ArrayList<>();
        for (WebElement el : priceElements) {
            actualPrices.add(Double.parseDouble(el.getText().replace("$", "")));
        }

        List<Double> sortedPrices = new ArrayList<>(actualPrices);
        Collections.sort(sortedPrices);
        assertEquals(sortedPrices, actualPrices, "הרשימה לא ממוינת מהזול ליקר");
    }

    @Test
    void testProductDescriptionMatch() {
        login();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_item")));

        List<WebElement> items = driver.findElements(By.className("inventory_item"));
        WebElement randomItem = items.get(new Random().nextInt(items.size()));

        String listDesc = randomItem.findElement(By.className("inventory_item_desc")).getText();
        randomItem.findElement(By.className("inventory_item_name")).click();

        WebElement detailDesc = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_details_desc")));
        assertEquals(listDesc, detailDesc.getText(), "התיאורים אינם תואמים");
    }

    private void login() {
        driver.get(BASE_URL);
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
    }
}
