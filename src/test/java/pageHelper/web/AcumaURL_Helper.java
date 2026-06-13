package pageHelper.web;

import Reporter.ExtentTestManager;
import com.relevantcodes.extentreports.LogStatus;
import core.baseDriverHelper;
import core.webHelper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class AcumaURL_Helper {
    public  webHelper webDriver;

    public AcumaURL_Helper(WebDriver driver)
    {
        webDriver=new baseDriverHelper(driver);
    }

    public void navigateToApplication(String URL) throws Exception
    {
        webDriver.GetURL(URL);

    }



}