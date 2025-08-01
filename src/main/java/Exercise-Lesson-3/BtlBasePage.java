package hw3;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BtlBasePage extends BasePage {
    public BtlBasePage(WebDriver driver) {
        super(driver);
    }

    public enum MainMenu {
        זכויות,
        קצבאות,
        שירותים,
        צור_קשר,
        אודות
    }

    public void clickOnMainMenu(MainMenu menu) {
        String menuText = menu.name().replace("_", " ");
        WebElement element = driver.findElement(By.xpath("//nav//a[text()='" + menuText + "']"));
        element.click();
    }

    public void clickOnSubMenu(String subMenuName) {
        WebElement element = driver.findElement(By.xpath("//nav//a[contains(text(),'" + subMenuName + "')]"));
        element.click();
    }

    @FindBy(id = "searchInput")
    private WebElement searchInput;

    @FindBy(css = "button.search-icon")
    private WebElement searchButton;

    public void search(String text) {
        searchInput.sendKeys(text);
        searchButton.click();
    }

    @FindBy(linkText = "סניפים וערוצי שירות")
    WebElement branchesButton;

    public BranchesPage goToBranchesPage() {
        branchesButton.click();
        return new BranchesPage(driver); // ניצור את BranchesPage בשלב הבא
    }

}
