
package learning;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.util.Set;

public class WindowsHandling {
    public static void main(String args[]) throws InterruptedException {

        WebDriver driver = new EdgeDriver();

        driver.navigate().to("https://testautomationpractice.blogspot.com/");

        // Store main window ID
        String mainWindow = driver.getWindowHandle();

        // Open new window
        driver.findElement(By.xpath("//button[@onclick='myFunction()']")).click();

        Set<String> windows = driver.getWindowHandles();

        // Switch to new window
        for (String window : windows) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        System.out.println("New Window: " + driver.getTitle());

        // Scroll in new window
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 1000)");

        Thread.sleep(2000);

        // Scroll to bottom of new window
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        Thread.sleep(2000);

        // Return to main window
        driver.switchTo().window(mainWindow);

        System.out.println("Main Window: " + driver.getTitle());

        // Scroll in main window
        js.executeScript("window.scrollTo(0, 1000)");

        Thread.sleep(2000);

        // Scroll to bottom of main window
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        Thread.sleep(2000);

        driver.quit();
    }
}
