package tests.ui;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utilities.ExcelUtility;

public class LoginUsingExcelData
{
    @DataProvider(name = "loginData")
    public Object[][] getData () throws Exception
    {
        return ExcelUtility.getExcelData("src/test/resources/LoginData.xlsx", "Login");
    }
    @Test(dataProvider = "loginData")
    public void loginDataDriven(String username , String password)
    {
        System.out.println(username);
        System.out.println(password);
    }

}
