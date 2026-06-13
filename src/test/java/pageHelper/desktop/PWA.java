package pageHelper.desktop;

import core.apiDriver;
import core.baseDriverHelper;
import core.desktopHelper;
import cucumber.api.java.en.Given;
import io.appium.java_client.windows.WindowsDriver;
import io.appium.java_client.windows.WindowsElement;
import org.testng.Assert;
import pageHelper.bddDriver;
import utils.DriverController;
import utils.Log;

public class PWA {
    public desktopHelper desktopDriver;
    private bddDriver DriverInstance;

    public PWA(bddDriver contextSteps, DriverController drivercontroler) throws Exception {
        this.DriverInstance = contextSteps;

        System.out.println(this.DriverInstance);
        desktopDriver=new baseDriverHelper(DriverInstance.getDesktopDriver());
    }


    @Given("^Launch PWA Application$")
    public void Launch() throws Exception
    {
        desktopDriver.Clickon(desktopDriver.getDesktopelement("//*[@Name='Help']"));

    }
   }
