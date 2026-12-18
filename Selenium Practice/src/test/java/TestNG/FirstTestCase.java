package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class FirstTestCase {
    WebDriver driver;

    @Test(priority=1,groups = {"group1"})
    void open() {
        driver = new EdgeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
        System.out.println("app opened");
    }

    @Test(priority=3,dependsOnMethods = {"open"},groups = {"group1"})
    void login() {
        driver.findElement(By.xpath("//button[@id='submit']")).click();
        System.out.println("logged in");
    }

    @Test(priority=2,dependsOnMethods = {"open"},groups = {"group2"})
    void addData() {
        driver.findElement(By.xpath("//input[@id='username']")).sendKeys("student");
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Password123");
        System.out.println("filled username and password");
    }

    @Test(priority=4,dependsOnMethods = {"open"},groups = {"group2"})
    void logout() {
        driver.findElement(By.xpath("//a[normalize-space()='Log out']")).click();
        System.out.println("logged out");
        driver.close();
    }

}
