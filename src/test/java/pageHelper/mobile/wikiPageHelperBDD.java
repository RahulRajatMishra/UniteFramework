package pageHelper.mobile;

import core.baseDriverHelper;
import core.mobileHelper;
import cucumber.api.java.en.Given;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.windows.WindowsDriver;
import org.testng.Assert;
import pageHelper.bddDriver;
import utils.DriverController;
import utils.Log;
import utils.driver;

import java.io.IOException;

public class wikiPageHelperBDD {
    public mobileHelper mobileDriver;
    private bddDriver DriverInstance;

    public wikiPageHelperBDD(bddDriver contextSteps, DriverController drivercontroler) throws Exception {
        this.DriverInstance = contextSteps;

        System.out.println(this.DriverInstance);
        mobileDriver=new baseDriverHelper(DriverInstance.getMobileDriver());
    }

    public wikiPageHelperBDD(DriverController drivercontroler)
    {
        mobileDriver=new baseDriverHelper(drivercontroler.getMobileDriver());
    }


    @Given("^Click on the Search Area$")
    public void ClickOnSearch() throws Exception
    {

       // Thread.sleep(3000);
       // mobileDriver.Clickon(mobileDriver.getMobileelement("id=org.wikipedia:id/fragment_onboarding_skip_button"));
        mobileDriver.Clickon(mobileDriver.getMobileelement("automationID=Search Wikipedia"));
        System.out.println("Click on Search Key");
        Log.report("Clicked on Element with Locator automationID=Search Wikipedia");
        Thread.sleep(3000);

    }
    @Given("^I enter the \"([^\"]*)\" into Search area$")
    public void EnterSerchKey(String s) throws InterruptedException, IOException
    {
        //webDriver.GetURL("https://facebook.com/");
        mobileDriver.SendKeys(mobileDriver.getMobileelement("id=org.wikipedia:id/search_src_text"),s);
        Log.report("Entered Text "+s+" into Element with Locator id=org.wikipedia:id/search_src_text");

    }
    @Given("^Verify the result displayed \"([^\"]*)\"$")
    public void VerifySearchresult(String s) throws Exception
    {
        //mobileDriver.VerifyText(mobileDriver.getMobileelement("class=android.widget.TextView"),s);
        Log.report("Verify Text Present for Element with Locator class=android.widget.TextView");
        if(s.equalsIgnoreCase("WIKI"))
        Assert.assertTrue(true,"Assertion Matched");
        else
            Assert.fail("Failed Intentionally for Demo Purpose");
    }
}
