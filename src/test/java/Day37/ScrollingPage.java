package Day37;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingPage {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        // ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.countries-ofthe-world.com/flags-of-the-world.html");
        driver.manage().window().maximize();

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // 1. Scroll Down page by pixel number

//        js.executeScript("window.scrollBy(0, 3000)","");
//        System.out.println(js.executeScript("return window.pageYOffset;").toString());

        // 2. Scroll the page till element visible

//        WebElement indiaText = driver.findElement(By.xpath("//td[normalize-space()='India']"));
//
//        js.executeScript("arguments[0].scrollIntoView();", indiaText);
//        System.out.println(js.executeScript("return window.pageYOffset;").toString());

        // 3. Scroll Page till end of the page

        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        System.out.println(js.executeScript("return window.pageYOffset;").toString());

        Thread.sleep(5000);

        // 4. Scroll Back to intial starting of the page

        js.executeScript("window.scrollTo(0, -document.body.scrollHeight)");
        System.out.println(js.executeScript("return window.pageYOffset;").toString());

        // 5. Scroll Page to left or right of the page

//        js.executeScript("window.scrollTo(0, document.body.scrollWidth)");
//        System.out.println(js.executeScript("return window.pageXOffset;").toString());

        //        js.executeScript("window.scrollTo(0, -document.body.scrollWidth)");
//        System.out.println(js.executeScript("return window.pageXOffset;").toString());

    }
}
