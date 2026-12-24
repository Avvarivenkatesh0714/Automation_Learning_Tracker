package Day38;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadlessTesting {
    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new"); // setting for headless mode of execution means without opening browser window


        WebDriver driver = new ChromeDriver(options);
        driver.get("https://demo.nopcommerce.com/");

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));

        WebElement button = driver.findElement(By.tagName("button"));
        String text = button.getText();
        System.out.println(text);

        if(text.equals("SEARCH")){
            button.click();
            System.out.println("Clicked");
        }

        else{
            driver.quit();
            System.out.println("Quited");
        }
//        driver.close();
    }
}
