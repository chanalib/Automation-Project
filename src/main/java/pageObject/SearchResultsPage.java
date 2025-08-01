package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchResultsPage extends BasePage {

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(tagName = "h1") // או כל תג שמכיל את כותרת הדף, לפי האתר האמיתי
    private WebElement pageTitle;

    public String getTitleText() {
        return pageTitle.getText();
    }
}
