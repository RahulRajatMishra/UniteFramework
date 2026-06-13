package pageHelper.desktop;

import Reporter.ExtentTestManager;
import com.relevantcodes.extentreports.LogStatus;
import core.baseDriverHelper;
import core.desktopHelper;
import cucumber.api.java.en.Given;
import io.appium.java_client.windows.WindowsDriver;
import org.openqa.selenium.WebDriver;
import pageHelper.bddDriver;

import java.io.IOException;

public class calculatorPageHelper {
    public desktopHelper desktopDriver;
    private bddDriver DriverInstance;
    public calculatorPageHelper(WindowsDriver driver)
    {
        desktopDriver=new baseDriverHelper(driver);
    }


    public calculatorPageHelper(bddDriver contextSteps) throws Exception {
        this.DriverInstance = contextSteps;

        System.out.println(this.DriverInstance);
        desktopDriver=new baseDriverHelper(DriverInstance.getDesktopDriver());
    }



    public void ClickonaNumber(String s) throws Exception
    {

        desktopDriver.Clickon(desktopDriver.getDesktopelement("name="+s+""));


    }

    public void ClikonanOperator(String s) throws Exception {
        desktopDriver.Clickon(desktopDriver.getDesktopelement("name="+s+""));
    }


    public void VerifyResult(String s) throws Exception
    {
        desktopDriver.VerifyText(desktopDriver.getDesktopelement("accessibityId=CalculatorResults"),s);


    }

}
