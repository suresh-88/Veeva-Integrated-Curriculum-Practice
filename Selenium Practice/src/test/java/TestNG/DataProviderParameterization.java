package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class DataProviderParameterization {
    WebDriver driver;

    @BeforeClass
    void openBrowser()
    {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test(dataProvider = "dp")
    void addData(String name,String password) throws InterruptedException {
        driver.get("https://practicetestautomation.com/practice-test-login/");
        driver.findElement(By.xpath("//input[@id='username']")).sendKeys(name);
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys(password);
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

    @DataProvider(name = "dp")
    Object[][] provideData() {
        Object[][] data = {
                {"teacher", "Password123"},
                {"admin", "Password123"},
                {"student", "Password123"},
                {"student", "password123"},
                {"Student", "Password123"}
        };
        return data;
    }

}
