package learning;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardActions {
    public static void main(String[] args) {
        WebDriver driver = new EdgeDriver();
        driver.get("https://text-compare.com/");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//textarea[@id='inputText1']")).sendKeys("Practicing Keyboard Actions");
        Actions act = new Actions(driver);
        //ctrl + a action
        act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
        //ctrl + c action
        act.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
        //tab action
        act.sendKeys(Keys.TAB).perform();
        //ctrl + v action
        act.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
        //opening link in new tab : ctrl+click
        WebElement link = driver.findElement(By.xpath("//a[@class='top-control-button top-control-pro']"));
        act.keyDown(Keys.CONTROL).click(link).keyUp(Keys.CONTROL).perform();

    }
}
