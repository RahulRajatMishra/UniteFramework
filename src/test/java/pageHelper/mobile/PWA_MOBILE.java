package pageHelper.mobile;

import core.baseDriverHelper;
import core.desktopDriver;
import core.desktopHelper;
import core.mobileHelper;
import cucumber.api.java.en.Given;
import pageHelper.bddDriver;
import utils.DriverController;

public class PWA_MOBILE {
    public mobileHelper mobileDriver;
    private bddDriver DriverInstance;

    public PWA_MOBILE(bddDriver contextSteps, DriverController drivercontroler) throws Exception {
        this.DriverInstance = contextSteps;

        System.out.println(this.DriverInstance);
        mobileDriver=new baseDriverHelper(DriverInstance.getMobileDriver());
    }


    @Given("^Launch PWA Application on mobile$")
    public void Launch() throws Exception
    {
        mobileDriver.Clickon(mobileDriver.getMobileelement("//*[@Name='Help']"));

    }
   }
