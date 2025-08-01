package pageObject;

import enums.TopMenuEnum;
import hw3.BranchesPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class BtlBasePage extends BasePage {

    public BtlBasePage(WebDriver driver) {
        super(driver);
    }

    // 🔘 התפריט הראשי (לפי טקסט הכפתור)
    @FindBy(css = ".mainMenu > li > a") // CSS לדוגמה, יש לעדכן לפי האתר
    private List<WebElement> mainMenuItems;

    // 🔘 תפריט משנה – נפתח לאחר מעבר עכבר
    @FindBy(css = ".subMenu > li > a") // גם כאן CSS לדוגמה
    private List<WebElement> subMenuItems;

    // 🔍 שדה חיפוש
    @FindBy(id = "#TopQuestions")
    private WebElement searchInput;

    // 🔍 כפתור זכוכית מגדלת
    @FindBy(css = "#ctl00_SiteHeader_reserve_btnSearch") // CSS לדוגמה
    private WebElement searchButton;

    // 🏢 כפתור סניפים
    @FindBy(linkText = "סניפים")
    private WebElement branchesButton;

    // 🧭 פעולה: לחץ על פריט בתפריט הראשי
    public void clickTopMenu(TopMenuEnum menuItem) {
        for (WebElement item : mainMenuItems) {
            if (item.getText().trim().equals(menuItem.getDisplayName())) {
                item.click();
                return;
            }
        }
        throw new RuntimeException("לא נמצא פריט בתפריט הראשי: " + menuItem);
    }

    // 🧭 פעולה: לחץ על תפריט משנה לפי טקסט
    public void clickSubMenu(String subMenuText) {
        for (WebElement item : subMenuItems) {
            if (item.getText().trim().equals(subMenuText)) {
                item.click();
                return;
            }
        }
        throw new RuntimeException("לא נמצא תפריט משנה: " + subMenuText);
    }

    // 🔍 פעולה: ביצוע חיפוש
    public void search(String text) {
        searchInput.sendKeys(text);
        searchButton.click();
    }

    // 🏢 פעולה: מעבר לעמוד הסניפים
    public BranchesPage goToBranchesPage() {
        branchesButton.click();
        return new BranchesPage(driver);
    }

    @FindBy(linkText = "סניפים וערוצי שירות")
    WebElement branchesLink;

    public BranchesPage goToBranches() {
        branchesLink.click();
        return new BranchesPage(driver);
    }
}
