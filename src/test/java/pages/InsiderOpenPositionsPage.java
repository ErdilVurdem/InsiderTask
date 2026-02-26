package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

import java.util.List;

public class InsiderOpenPositionsPage {
    public InsiderOpenPositionsPage(){
        PageFactory.initElements(Driver.getDriver(),this);
    }
    @FindBy(xpath = "//div[normalize-space()='Location']")
    public WebElement locationDropdown; // Location filtreleme butonu

    @FindBy(css = "a[href*='Software%20Development&location=Istanbul%2C%20Turkiye']")
    public WebElement istanbulTurkiyeLocationButton; // İstanbul, Turkiye location butonu

    @FindBy(xpath = "//div[normalize-space()='Software Development']")
    public WebElement teamDropdown; // Team filtreleme butonu

    @FindBy(css = "a[href*='team=Quality%20Assurance']")
    public WebElement qaTeamButton; // QA Team Butonu

    @FindBy(css = "h5[data-qa='posting-name']")
    public List<WebElement> allPostingNames; // Tüm ilanların isim listesi

    @FindBy(css = "span.sort-by-location.posting-category.small-category-label.location")
    public List<WebElement> allLocationLabels; // Tüm ilanların bulunduğu şehir listesi

    @FindBy(css = "a[class='posting-btn-submit template-btn-submit hex-color']")
    public List<WebElement> applyButtonList; // Tüm ilanlardaki Apply butonlarının listesi

}
