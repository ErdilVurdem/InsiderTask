package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class InsiderSubmitApplicationPage {
    public InsiderSubmitApplicationPage(){
        PageFactory.initElements(Driver.getDriver(),this);
    }

    @FindBy (id="resume-upload-input")
    public WebElement resumeUploadButton; // Resume ekleme butonu

}
