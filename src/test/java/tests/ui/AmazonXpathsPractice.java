package tests.ui;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AmazonXpathsPractice
{
    public static void main (String[] args)
    {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //Locating Using Normal Xpath.
        WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id = 'twotabsearchtextbox']")));
        searchField.click();
        searchField.sendKeys("HP Laptops");
        //Locating Using Multiple Attributes
        WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type = 'submit' and @value = 'Go']")));
        searchButton.click();
        WebElement secondProduct = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@data-index = '4']")));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true)" , secondProduct);
        WebElement addtocart = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@data-index = '4']//input[@aria-label = 'Add to cart']")));
        addtocart.click();
        WebElement gotocart = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@id = 'nav-cart']")));
        gotocart.click();
    }
}
