package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;

public class XMLParameterization {
    WebDriver driver;

    @BeforeClass
    @Parameters({"browser"})
    void openBrowser(String browser)
    {
        switch (browser.toLowerCase()) {
            case "chrome":driver = new ChromeDriver();break;
            case "edge":driver = new EdgeDriver();break;
            default:
                System.out.println("Browser not recognized");
                Assert.fail();
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test()
    void addData() throws InterruptedException {
        driver.get("https://practicetestautomation.com/practice-test-login/");
        driver.findElement(By.xpath("//input[@id='username']")).sendKeys("student");
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Password123");
        driver.findElement(By.xpath("//button[@id='submit']")).click();
        Thread.sleep(2000);
        boolean login = driver.findElement(By.tagName("h1")).isDisplayed();
        if (login) {
            Assert.assertTrue(true);
        }
        else
            Assert.fail();
    }

    @AfterClass
    void closeBrowser()
    {
        driver.quit();
    }

}
