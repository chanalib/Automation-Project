package base;

import managers.DriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

public abstract class BaseTest {

    protected WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = DriverManager.getDriver();
        driver.get("https://www.btl.gov.il"); //פתיחת אתר ביטוח לאומי
    }

    @AfterEach
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
