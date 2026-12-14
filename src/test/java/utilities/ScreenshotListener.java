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
    public void onTestFailure(ITestResult result)
    {
        BaseTest test = (BaseTest) result.getInstance();
        WebDriver driver = test.getDriver();

        try
        {
            //Create Folder to Save Screenshots
            Files.createDirectories(Paths.get("Screenshots"));

            //Generate Unique Timestamp
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

            //Generate FileName
            String fileName = result.getName() + "_" + timestamp + ".png";

            //Capture Screenshot and store it in a temporary folder
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            //Create a Permanent file (Destination)
            File destination = new File("Screenshots/" + fileName);

            //Copy Screenshot from Temporary to Permanent File
            Files.copy(source.toPath() , destination.toPath());
            System.out.println("Screenshot Saved" + destination.getAbsolutePath() );
        }
        catch (Exception e)
        {
            System.out.println ("Failed to Save!!!!" + e.getMessage());
        }

    }
}
