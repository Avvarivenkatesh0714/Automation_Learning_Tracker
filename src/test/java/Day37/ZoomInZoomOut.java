package Day37;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ZoomInZoomOut {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.countries-ofthe-world.com/flags-of-the-world.html");
//        Thread.sleep(3000);
//        driver.manage().window().minimize();
//        Thread.sleep(3000);
        driver.manage().window().maximize();

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("document.body.style.zoom='50%'");
        System.out.println("Zoomed out 50%");
        Thread.sleep(3000);
        js.executeScript("document.body.style.zoom='100%'");
        System.out.println("Zoomed in back to 100%");
    }
}
