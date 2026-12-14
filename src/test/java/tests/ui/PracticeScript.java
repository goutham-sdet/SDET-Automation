package tests.ui;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class PracticeScript
{
    @Test
    public static void main (String[] args)
    {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement signin = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id = 'nav-link-accountList']")));
        Actions actions = new Actions(driver);
        actions.moveToElement(signin).perform();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class = 'nav-action-signin-button']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name = 'email']"))).sendKeys("9035823129");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type= 'submit']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='password']"))).sendKeys("Virat1825#");
        wait.until(ExpectedConditions.elementToBeClickable(By.id("signInSubmit"))).click();

        String successmsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-link-accountList-nav-line-1"))).getText();
        Assert.assertEquals(successmsg , "Hello, Goutham");
        System.out.println("Login Successfull Confirmation : " + successmsg);
        System.out.println(successmsg.equals("Hello, Goutham"));

        WebElement allDD = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("searchDropdownBox")));
        Select select = new Select(allDD);
        select.selectByVisibleText("Watches");
        wait.until(ExpectedConditions.elementToBeClickable(By.id("nav-search-submit-button"))).click();

        WebElement ratings = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//h3[text() = 'Customer Reviews']")));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true)" , ratings);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value = '4']//parent::*/i"))).click();
        WebElement firstItem = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@data-test-index='0']")));
        js.executeScript("arguments[0].scrollIntoView(true)" , firstItem );
        String price = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@data-test-index='0']//div[@data-testid='price-section']"))).getText();
        System.out.print("The Price of first Item is : " + price);
        js.executeScript("window.scrollTo( 0 , 0);");
        driver.quit();
    }
}
