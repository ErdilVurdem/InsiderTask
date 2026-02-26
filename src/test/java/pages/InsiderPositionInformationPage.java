package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

import java.util.List;

public class InsiderPositionInformationPage {
    public InsiderPositionInformationPage(){
        PageFactory.initElements(Driver.getDriver(),this);
    }

    @FindBy(css = "a[class='postings-btn template-btn-submit hex-color']")
    public List<WebElement> applyForThisJobButtons; // Apply For This Job butonları

}
