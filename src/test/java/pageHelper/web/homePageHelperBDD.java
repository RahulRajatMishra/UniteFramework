package pageHelper.web;

import Reporter.ExtentTestManager;
import com.cucumber.listener.Reporter;
import com.relevantcodes.extentreports.LogStatus;
import core.baseDriverHelper;
import core.webHelper;
import cucumber.api.java.en.Given;
import org.openqa.selenium.WebDriver;
import pageHelper.bddDriver;
import utils.DriverController;
import utils.Log;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class homePageHelperBDD {
    public  webHelper webDriver;
    private bddDriver DriverInstance;

    public homePageHelperBDD(bddDriver contextSteps, DriverController drivercontroler) throws Exception {
        this.DriverInstance = contextSteps;
        System.out.println("triggered bdd contructoctor");
        System.out.println(this.DriverInstance);
        webDriver=new baseDriverHelper(DriverInstance.getWebDriver());
    }
    public homePageHelperBDD(DriverController drivercontroler)
    {
        webDriver=new baseDriverHelper(drivercontroler.getDriver());
    }



    @Given("^I am on the Homepage of Google$")
    public void SearchTesting() throws Throwable
    {
        //webDriver.GetURL("https://facebook.com/");
Thread.sleep(10000);
        System.out.println("This method used in TDD");
        System.out.println(webDriver.GetTitle());
        webDriver.VerifyTitle("Google");
        Log.report("Verify Page Title as Google");

        //Log.ReportAccessbility();
        Log.report("Run the Accessibility test on Page");

    }
    @Given("^I enter the \"([^\"]*)\" into Search box$")
    public void EnterSerchKey(String s) throws Throwable {
        //webDriver.GetURL("https://facebook.com/");
        //Thread.sleep(10000);
        System.out.println("This method used in TDD");
        System.out.println(webDriver.GetTitle());
        webDriver.SendKeys(webDriver.getwebelement("//*[@name='q']"), s);
        Log.report("Step: Search Keyword Entered Successfully as :<b>"+s+"</b>");
        //Reporter.addStepLog( "Step: Search Keyword Entered Successfully as :<b>"+s+"</b>");

        //DriverInstance.Run_AccessibilityTest();
        //Log.ReportAccessbility();
    }
    @Given("^Click on Suggestion \"([^\"]*)\" from Suggestion list$")
    public void Click_on_Suggestion(String s) throws Throwable
    {
        //webDriver.GetURL("https://facebook.com/");
        //Thread.sleep(10000);
        System.out.println("This method used in TDD");
        System.out.println(webDriver.GetTitle());
        webDriver.VerifyTitle("Google");

        webDriver.Clickon(webDriver.getwebelement("//*[contains(text(),'"+s.toLowerCase()+"')]"));
        Log.report("Step: Clicked on the Respective Suggestion");

        //Reporter.addStepLog("Step: Clicked on the Respective Suggestion");
        //DriverInstance.Run_AccessibilityTest();
        //Log.ReportAccessbility();

    }
    @Given("^Verify that the Search result diplayed result as \"([^\"]*)\"$")
    public void VerifySearchresult(String s) throws Throwable
    {

        webDriver.VerifyTitle("Google");
       // webDriver.Clickon(webDriver.getwebelement("//h3/span[contains(text(),'"+s+"')]"));
        webDriver.VerifyText(webDriver.getwebelement("//h3"),s);
        //ExtentTestManager.getTest().log(LogStatus.PASS, " Step: Verified the Search result");
        //Reporter.addStepLog("Step: Verified the Search result");
        Log.report("Step: Verified the Search result");
        //DriverInstance.Run_AccessibilityTest();
        //Log.ReportAccessbility();
    }

    public void VerifyPageLoaded() throws InterruptedException, IOException
    {
        webDriver.isElementPresent("//*[@name='q']");
        Log.report("Step: Verified the Element Present with Locator //*[@name='q']");

    }

}
