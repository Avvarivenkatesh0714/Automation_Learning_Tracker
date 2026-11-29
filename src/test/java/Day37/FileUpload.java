package Day37;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
        driver.manage().window().maximize();

        // SIngle file upload

        driver.findElement(By.xpath("//input[@id='singleFileInput']"))
                .sendKeys("C:\\Users\\AvvariVenkatesh\\Desktop\\Adhaar.pdf");
        driver.findElement(By.xpath("//button[normalize-space()='Upload Single File']"))
                .click();

        System.out.println(driver.findElement(By.xpath("//p[@id='singleFilePath']")).getText());
        if(driver.findElement(By.xpath("//p[@id='singleFilePath']")).getText().contains("Adhaar.pdf")){
            System.out.println("File uploaded successfully");
        }
        else{
            System.out.println("File not uploaded");
        }

        // mutiple file upload

        String file1 = "C:\\Users\\AvvariVenkatesh\\Desktop\\Adhaar.pdf";
        String file2 = "C:\\Users\\AvvariVenkatesh\\Downloads\\Application Form.pdf";

        driver.findElement(By.xpath("//input[@id='multipleFileInput']"))
                .sendKeys(file1 + "\n" + file2);
        driver.findElement(By.xpath("//button[normalize-space()='Upload Multiple Files']"))
                .click();
    }
}
