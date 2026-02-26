package utilities;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Set;

public class ReusableMethods {

    public static void wait(int second){
        try {
            Thread.sleep(second*1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static String getScreenshot(String name) throws IOException {
        String date = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        TakesScreenshot ts = (TakesScreenshot) Driver.getDriver();
        File source = ts.getScreenshotAs(OutputType.FILE);
        String target = System.getProperty("user.dir") + "/test-output/Screenshots/" + name + date + ".png";
        File finalDestination = new File(target);
        FileUtils.copyFile(source, finalDestination);
        return target;
    }

    public static void scrollToElement(WebElement element) {
        JavascriptExecutor jse = (JavascriptExecutor) Driver.getDriver();
        jse.executeScript("arguments[0].scrollIntoView();", element);
        wait(1); // elementi bulmak için fazla kaydırma yapıldığı durumlarda alttaki methodun da çalışabilmesi için 1 saniye beklenir
        scrollPageCertainAmount(0, -200);
        // burada 200 pixel yukarı kaydırma yapılmasının sebebi bazı durumlarda  JavascriptExecutor'ın yaptığı kaydırma
        // işlemi sonrasında elementin sayfada gözükmeyecek şekilde yukarıda kalması ve böylece
        // ElementClickInterceptedException atması durumunun önüne geçmektir.
    }

    public static void scrollPageCertainAmount(int horizontal, int vertical) {
        JavascriptExecutor javascriptExecutor = (JavascriptExecutor) Driver.getDriver();
        javascriptExecutor.executeScript("window.scrollBy(" + horizontal + "," + vertical + ")");
    }

}





