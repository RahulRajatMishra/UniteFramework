package pageHelper.desktop;

import core.apiDriver;
import core.baseDriverHelper;
import core.desktopHelper;
import cucumber.api.java.en.Given;
import io.appium.java_client.windows.WindowsDriver;
import org.testng.Assert;
import pageHelper.bddDriver;
import utils.DriverController;
import utils.Log;

public class calculatorPageHelperBDD {
    public desktopHelper desktopDriver;
    private bddDriver DriverInstance;

    public calculatorPageHelperBDD(bddDriver contextSteps, DriverController drivercontroler) throws Exception {
        this.DriverInstance = contextSteps;

        System.out.println(this.DriverInstance);
        desktopDriver=new baseDriverHelper(DriverInstance.getDesktopDriver());
    }
    public calculatorPageHelperBDD(DriverController drivercontroler)
    {
        desktopDriver=new baseDriverHelper(drivercontroler.getDesktopDriver());
    }

    @Given("^Click on number OK$")
    public void ClickonOK(String s) throws Exception
    {

        desktopDriver.Clickon(desktopDriver.getDesktopelement("name="+s+""));
        Log.report("Clicked on Element with Locator"+"name="+s+"");
        
    }
    @Given("^Click on number \"([^\"]*)\"$")
    public void ClickonaNumber(String s) throws Exception
    {

        desktopDriver.Clickon(desktopDriver.getDesktopelement("name="+s+""));
        Log.report("Clicked on Element with Locator"+"name="+s+"");

    }

    @Given("^Enter \"([^\"]*)\" in \"([^\"]*)\"$")
    public void EnterText(String s, String v) throws Exception
    {

        //desktopDriver.Clickon(desktopDriver.getDesktopelement("name="+s+""));
        if(s.equalsIgnoreCase("UserName"))
            desktopDriver.SendKeys(desktopDriver.getDesktopelement("//*[@AutomationId='UserTxt']"), v);

        else if(s.equalsIgnoreCase("Password"))
            desktopDriver.SendKeys(desktopDriver.getDesktopelement("//*[@AutomationId='txtPassword']"),v);
        else {

            desktopDriver.Clickon(desktopDriver.getDesktopelement("name=" + s));
            desktopDriver.EnterText(v);
        }
        Log.report("Entered "+v+" Element into element with Locator"+"name="+s+"");
    }

    @Given("^Click on Operator \"([^\"]*)\"$")
    public void ClikonanOperator(String s) throws Exception {
        desktopDriver.Clickon(desktopDriver.getDesktopelement("name="+s+""));
        Log.report("Clicked on Element with Locator"+"name="+s+"");
    }

    @Given("^Verify the result as \"([^\"]*)\"$")
    public void VerifyResult(String s) throws Exception
    {
        desktopDriver.VerifyText(desktopDriver.getDesktopelement("accessibityId=CalculatorResults"),s);
        Log.report("Verify the Text for element "+"name="+s+"");
        Assert.fail("Failed Intentionally");
    }

}
