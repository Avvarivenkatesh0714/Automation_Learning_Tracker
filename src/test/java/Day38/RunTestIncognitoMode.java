package Day38;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class RunTestIncognitoMode {
    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito"); // setting for incognito mode of execution means without opening

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://testautomationpractice.blogspot.com/");

        String title = driver.getTitle();

        if(title.isEmpty()){
            System.out.println("Test Failed");
        }
        else{
            System.out.println("Test Passed");
            System.out.println("Title of the page is: " + title);
        }
    }
}
