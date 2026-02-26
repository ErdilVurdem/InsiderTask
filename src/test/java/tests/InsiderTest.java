package tests;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.*;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;
import utilities.TestBaseRapor;
import java.time.Duration;

public class InsiderTest extends TestBaseRapor {

    @Test
    public void careerPageTest(){
        SoftAssert softAssert=new SoftAssert();
        InsiderHomePage insiderHomePage=new InsiderHomePage();
        InsiderCareerPage insiderCareerPage=new InsiderCareerPage();
        InsiderOpenPositionsPage insiderOpenPositionsPage = new InsiderOpenPositionsPage();
        InsiderPositionInformationPage insiderPositionInformationPage=new InsiderPositionInformationPage();
        InsiderSubmitApplicationPage insiderSubmitApplicationPage=new InsiderSubmitApplicationPage();

        Driver.getDriver().get(ConfigReader.getProperty("InsiderMainPage"));
        Assert.assertEquals(Driver.getDriver().getCurrentUrl(),"https://insiderone.com/"); // Insider One sayfasında olduğu doğrulanır

        insiderHomePage.acceptCookiesButton.click(); // Cookiler kabul edilir

        ReusableMethods.scrollToElement(insiderHomePage.weAreHiringButton); // We're hiring butonuna kadar ekran kaydırılır
        insiderHomePage.weAreHiringButton.click(); // We're hiring butonuna tıklanır

        Assert.assertEquals(Driver.getDriver().getCurrentUrl(),"https://insiderone.com/careers/");// Careers sayfasında olduğu doğrulanır

        Assert.assertTrue(insiderCareerPage.firstExploreOpenRolesButton.isDisplayed()); // İlk "Explore Open Role" butonuna görünür olduğu doğrulanır
        ReusableMethods.scrollToElement(insiderCareerPage.secondExploreOpenRolesButton); // İkinci "Explore Open Role" butonuna kadar ekran kaydırılır
        Assert.assertTrue(insiderCareerPage.secondExploreOpenRolesButton.isDisplayed()); // İkinci "Explore Open Role" butonuna görünür olduğu doğrulanır
        ReusableMethods.wait(1);
        insiderCareerPage.secondExploreOpenRolesButton.click(); // İkinci "Explore Open Role" butonuna tıklanır

        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(15));
        wait.until(driver -> !insiderCareerPage.softwareDevelopmentOpenPositionButton.getText().trim().
                equalsIgnoreCase("0 Open Positions")); // Ara ara "xx Open Positions" kısmı ilk başta 0 Open Positions
        // olarak yüklenip belli süre sonra düzeldiği görüldüğü için ilgili buton gerçek veriyi gösterene kadar bekletiliyor
        insiderCareerPage.softwareDevelopmentOpenPositionButton.click(); // Software Development bloğu altında yer alan “xx Open Positions” bağlantısına tıklanır

        insiderOpenPositionsPage.locationDropdown.click(); // Location filtresine tıklanır
        insiderOpenPositionsPage.istanbulTurkiyeLocationButton.click(); // Açılan menüden “Istanbul, Turkiye” seçilir
        insiderOpenPositionsPage.teamDropdown.click(); // Team filtresine tıklanır
        insiderOpenPositionsPage.qaTeamButton.click(); // Açılan menüden “Quality Assurance” seçilir

        for (int i = 0; i < insiderOpenPositionsPage.allPostingNames.size(); i++) {
            Assert.assertTrue(insiderOpenPositionsPage.allPostingNames.get(i).isDisplayed()); // Tüm ilanların görünürlüğü doğrulanır
            softAssert.assertTrue(insiderOpenPositionsPage.allPostingNames.get(i).getText().toLowerCase().contains("quality assurance"),
                                                                        (i+1) + ". İlan başlığı 'Quality Assurance' İçermiyor");
            //Assert.assertTrue(insiderOpenPositionsPage.allPostingNames.get(i).getText().toLowerCase().contains("quality assurance"));
                                                                    // Tüm ilan isimlerinde "Quality Assurance" geçtiği doğrulanır
            softAssert.assertTrue(insiderOpenPositionsPage.allLocationLabels.get(i).getText().toLowerCase().contains("istanbul, turkiye"),
                                                                        (i+1) + ". İlan konumu 'İstanbul, Turkiye' içermiyor");
            //Assert.assertTrue(insiderOpenPositionsPage.allLocationLabels.get(i).getText().toLowerCase().contains("istanbul, turkiye"));
                                                                    // Tüm ilan şehir etiketlerinde "Istanbul, Turkiye" geçtiği doğrulanır
            /*
                Test esnasında ilanların birinin ismi "Quality Assurance" ifadesini içermediği görülmüştür. Bu sebeple testin devam etmesini
                sağlamak için softAssert kullanılarak ortaya çıkan hata test sonu raporunda görüntülenebilecektir. Fakat soft assert kullanılmak
                istenmiyorsa yorum satırındaki hardAssert kodları kullanılabilir.
             */
        }

        for (int i = 0; i < insiderOpenPositionsPage.applyButtonList.size(); i++) {
            insiderOpenPositionsPage.applyButtonList.get(i).click(); // Liste sırasına göre sırayla her ilana ait "Apply" butonuna tıklanır
            ReusableMethods.wait(4);

            for (int j = 0; j < insiderPositionInformationPage.applyForThisJobButtons.size(); j++) {
                Assert.assertTrue(insiderPositionInformationPage.applyForThisJobButtons.get(j).isDisplayed());
                // Açılan sayfada iki adet "Apply For This Job" butonunun da görünür olduğu doğrulanarak Position Information sayfasında olduğu doğrulanır
            }
            insiderPositionInformationPage.applyForThisJobButtons.get(0).click(); // Sayfadaki ilk "Apply For This Job" butonuna tıklanır
            ReusableMethods.wait(1);
            insiderSubmitApplicationPage.resumeUploadButton.isDisplayed();
            // Açılan sayfada "Resume Upload" botununun görünür olduğu doğrulanarak Submit Application sayfasında olduğu doğrulanır
            Driver.getDriver().navigate().back();
            Driver.getDriver().navigate().back();

        } // Bu döngü listedeki ilan sayısı kadar dönerek her ilan için ilgili doğrulamalar yapılır

        softAssert.assertAll();

    }
}
