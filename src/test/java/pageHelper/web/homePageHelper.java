package pageHelper.web;

import java.io.IOException;

import com.relevantcodes.extentreports.LogStatus;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import Reporter.ExtentTestManager;
import core.apiHelper;
import core.baseDriverHelper;
import core.webHelper;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.When;
import io.restassured.specification.RequestSpecification;
import org.testng.Reporter;
import pageHelper.bddDriver;
import utils.driver;
public class homePageHelper  {
    public  webHelper webDriver;
    private bddDriver DriverInstance;
    public homePageHelper(WebDriver driver)
    {
        webDriver=new baseDriverHelper(driver);
    }

    public homePageHelper(bddDriver contextSteps) throws Exception {
        this.DriverInstance = contextSteps;

        System.out.println(this.DriverInstance);
        webDriver=new baseDriverHelper(DriverInstance.getWebDriver());
    }



    public void SearchTesting() throws InterruptedException
    {
        //webDriver.GetURL("https://facebook.com/");
        Thread.sleep(10000);
        System.out.println("This method used in TDD");
        System.out.println(webDriver.GetTitle());
        webDriver.VerifyTitle("Google");

    }

    public void EnterSerchKey(String s) throws InterruptedException, IOException
    {
        //webDriver.GetURL("https://facebook.com/");
        //Thread.sleep(10000);
        System.out.println("This method used in TDD");
        System.out.println(webDriver.GetTitle());
        webDriver.SendKeys(webDriver.getwebelement("//*[@name='q']"), s);
        ExtentTestManager.getTest().log(LogStatus.PASS, " Step: Search Keyword Entered Successfully as :<b>"+s+"</b>");
//        if(webDriver.isElementPresent("//*[contains(text(),'"+s.toLowerCase()+"')]"))
//        {
//            webDriver.SendkeaboardKeys(webDriver.getwebelement("//*[@name='q']"),Keys.ENTER);
//        }

    }

    public void VerifyPageLoaded() throws InterruptedException, IOException
    {
        webDriver.isElementPresent("//*[@name='q']");

    }

    public void Click_on_Suggestion(String s) throws Exception
    {
        //webDriver.GetURL("https://facebook.com/");
        //Thread.sleep(10000);
        System.out.println("This method used in TDD");
        System.out.println(webDriver.GetTitle());
        webDriver.VerifyTitle("Google");
       // webDriver.SendKeys(webDriver.getwebelement("//*[@name='q']"), String.valueOf(Keys.ENTER));
        webDriver.Clickon(webDriver.getwebelement("//*[contains(text(),'"+s.toLowerCase()+"')]"));
        ExtentTestManager.getTest().log(LogStatus.PASS, " Step: Clicked on the Respective Suggestion");


    }

    public void VerifySearchresult(String s) throws Exception
    {

        //webDriver.VerifyTitle("Google");
       // webDriver.Clickon(webDriver.getwebelement("//h3/span[contains(text(),'"+s+"')]"));
        if(webDriver.isElementPresent("//*[@name='q']"))
        {
            webDriver.SendkeaboardKeys(webDriver.getwebelement("//*[@name='q']"),Keys.ENTER);
        }
        webDriver.VerifyText(webDriver.getwebelement("//h3"),s);
        ExtentTestManager.getTest().log(LogStatus.PASS, " Step: Verified the Search result");

    }

}
