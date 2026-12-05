package Day38;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.time.Duration;

public class CaptureScreenshots {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        // 1. Full page screenshot
        TakesScreenshot ts = (TakesScreenshot) driver;
        File sourceFile = ts.getScreenshotAs(OutputType.FILE);

        File targetFile = new File("C:\\Users\\AvvariVenkatesh\\IdeaProjects\\Test\\src\\test\\screenshots\\fullpage.png");
      //  File targetFile = new File(System.getProperty("user.dir")+"\\screenshots\\fullpage.png");
        sourceFile.renameTo(targetFile); //copy sourcefile to targetfile

        Thread.sleep(5);

        // 2. screenshot for specific section

        WebElement specificSection = driver.findElement(By.xpath("//div[@id='Wikipedia1']"));

        File sp = specificSection.getScreenshotAs(OutputType.FILE);
        File section = new File("C:\\Users\\AvvariVenkatesh\\IdeaProjects\\Test\\src\\test\\screenshots\\specifc_section.png");

        sp.renameTo(section);

        // 3. WebElement (same like that steps as above)

        driver.quit();

    }
}
