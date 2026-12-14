package tests.ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.ScreenshotListener;

@Listeners(ScreenshotListener.class)
public class FailureScreenshotCaptureTest extends BaseTest
{
    @Test
    public void verifyScreenshotCapture()
    {
        Assert.fail("Intentional Failure to check screenshot Capture!!!");
    }
}
