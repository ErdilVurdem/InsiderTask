package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class InsiderHomePage {
    public InsiderHomePage(){
        PageFactory.initElements(Driver.getDriver(),this);
    }
    @FindBy (id="wt-cli-accept-all-btn")
    public WebElement acceptCookiesButton; // Cookileri kabul et butonu

    @FindBy(xpath = "//a[@data-text=\"We're hiring\"]")
    public WebElement weAreHiringButton; // We're hiring botunu


}
