package Day39;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class BrokenLinks {

    public static void main(String[] args) throws IOException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("http://www.deadlinkcity.com/");
        driver.manage().window().maximize();

        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total no of Links:"+ links.size());

        for(WebElement link : links){
            String hrefAttriValue = link.getAttribute("href");

            if(hrefAttriValue == null || hrefAttriValue.isEmpty()){
                System.out.println("href value is null or empty. Can't able to check");
                continue;
            }

            //hit url tp server

           try{
               URL linkUrl = new URL(hrefAttriValue); // converted from String to URL format
               HttpURLConnection conn = (HttpURLConnection) linkUrl.openConnection(); // Connected with the server
               conn.connect(); // connected and send request to the server

               int responseCode = conn.getResponseCode();

               if(responseCode >= 400){
                   System.out.println(hrefAttriValue+" is broken link");
               }
               else{
                   System.out.println(hrefAttriValue+" is valid link");
               }
           } catch (Exception e) {
               throw new RuntimeException(e);
           }

        }

    }
}
