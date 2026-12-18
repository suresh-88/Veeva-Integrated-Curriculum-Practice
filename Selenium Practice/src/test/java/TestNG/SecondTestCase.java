package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class SecondTestCase {

    @Test(priority=1,groups = {"group1"})
    void open() {
        System.out.println("app opened");
    }

    @Test(priority=3,groups = {"group2"})
    void login() {
        System.out.println("logged in");
    }

    @Test(priority=2,groups = {"group1","group2","functional"})
    void addData() {
        System.out.println("filled user credentials");
    }

    @Test(priority=4,groups = {"group1","group2","functional"})
    void closeApp() {
        System.out.println("app closed");
    }

}
