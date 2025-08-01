package hw3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BranchesPage extends BtlBasePage {

    @FindBy(xpath = "//h1[contains(text(),'סניפים וערוצי שירות')]")
    private WebElement pageTitle;

    @FindBy(css = ".branch-list .branch-item a") // בודק את הקישור לסניף ראשון
    private WebElement firstBranchLink;

    public BranchesPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        return pageTitle.isDisplayed();
    }

    public void clickFirstBranch() {
        firstBranchLink.click();
    }
}


