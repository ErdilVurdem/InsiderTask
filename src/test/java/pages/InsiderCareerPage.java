package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class InsiderCareerPage {
    public InsiderCareerPage(){
        PageFactory.initElements(Driver.getDriver(),this);
    }
    @FindBy(css = "a[class='inso-btn inso-btn-m inso-btn-primary inso-rounded']")
    public WebElement firstExploreOpenRolesButton; // İlk Explore Open Role Butonu

    @FindBy(css = "a[class='inso-btn inso-btn-s inso-btn-primary']")
    public WebElement secondExploreOpenRolesButton; // İkinci Explore Open Role Butonu

    @FindBy(css = "a[href*='Software%20Development']")
    public WebElement softwareDevelopmentOpenPositionButton; // Software Developmenttaki Açık Pozisyonlara Yönlendirme Butonu

}
