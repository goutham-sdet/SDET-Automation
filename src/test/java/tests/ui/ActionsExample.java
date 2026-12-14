package tests.ui;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ActionsExample
{
    public static void main (String[] args)
    {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");
        WebDriverWait wait = new WebDriverWait(driver , Duration.ofSeconds(10));

        //Locate the Element to be Hovered.
        WebElement hoverButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("searchDropdownBox")));
        String hoverText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("searchDropdownDescription"))).getText();
        Actions action = new Actions(driver);
        action.moveToElement(hoverButton).perform();
        System.out.println("Mouse Hover action successfull!!");
    }
}
