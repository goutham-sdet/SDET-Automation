package utilities;

import base.BaseTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotListener implements ITestListener
{
    @Override
    public void onTestFailure(ITestResult result) {
        BaseTest test = (BaseTest) result.getInstance();
        WebDriver driver = test.getDriver();

        //Create Folder to Save Screenshots
        try {
            Files.createDirectories(Paths.get("screenshots"));

            //Generate Unique timestamp
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

            //Create Filename
            String fileName = result.getName() + "_" + timestamp + ".png";

            //Capture Screenshot in a Temporay Folder
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            //Create a Permanent File in the desired Folder
            File destination = new File("screenshots/" + fileName);

            //Copy Screenshot file from temporary to permanent Folder
            Files.copy(source.toPath(), destination.toPath());

            System.out.println(" Screenshot captured !!! " + destination.getAbsolutePath());
        }
        catch (Exception e)
        {
            System.out.println("Failed to Capture Screenshot !! : " + e.getMessage());
        }
    }
}
