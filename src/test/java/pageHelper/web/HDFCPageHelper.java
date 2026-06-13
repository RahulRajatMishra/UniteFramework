//package pageHelper.web;
//
//import core.baseDriverHelper;
//import core.webHelper;
//import cucumber.api.java.en.Given;
//import org.dom4j.DocumentException;
//import org.openqa.selenium.WebElement;
//import pageHelper.bddDriver;
//import utils.DriverController;
//import utils.Log;
//import utils.PropertyReader;
//import utils.xmlreader;
//
//import java.io.IOException;
//
//public class HDFCPageHelper {
//    public  webHelper webDriver;
//    private bddDriver DriverInstance;
//    public PropertyReader propertyReader;
//    public xmlreader hdfc_Locators;
//
//    public HDFCPageHelper(bddDriver contextSteps, DriverController drivercontroler) throws Exception {
//        this.DriverInstance = contextSteps;
//        System.out.println("triggered bdd contructoctor");
//        System.out.println(this.DriverInstance);
//        webDriver=new baseDriverHelper(DriverInstance.getWebDriver());
//        propertyReader=new PropertyReader();
//        hdfc_Locators=new xmlreader("");
//    }
//    public HDFCPageHelper(DriverController drivercontroler)
//    {
//        webDriver=new baseDriverHelper(drivercontroler.getDriver());
//    }
//
//    @Given("^Launch the Application$")
//    public void launchApplication(String url, String username, String password) throws Throwable//, String mobileNumber, String otp) throws Throwable {
//    {
//        webDriver.OpenURL(propertyReader.readproperty(url));
//    }
//    @Given("^Login into Application with \"([^\"]*)\" and \"([^\"]*)\"$")
//    public void loginWithMobile(String hdfc_number, String hdfc_otp) throws Throwable {
//        //webDriver.waitForElementToBeClickable(hdfc_Locators.getlocator("//HDFC//mobileField"));
//        webDriver.SendKeys(webDriver.getwebelement(hdfc_Locators.getlocator("//HDFC//mobileField")),hdfc_number);
//        //webDriver.getwebelement(hdfc_Locators.getlocator("//HDFC//mobileField")).sendKeys(propertyReader.readproperty(hdfc_number));
//        if (webDriver.isElementPresent(getButtonXpath("Accept")))
//            webDriver.Clickon(webDriver.getwebelement(hdfc_Locators.getlocator("//HDFC//cookieCross")));
//
//        webDriver.Clickon(webDriver.getwebelement(getButtonXpath("Get OTP")));
//       // webDriver.waitForElementToBeClickable(hdfc_Locators.getlocator("//HDFC//otpField"));
//        webDriver.SendKeys(webDriver.getwebelement(hdfc_Locators.getlocator("//HDFC//otpField")),hdfc_otp);
//       // webDriver.getwebelement(hdfc_Locators.getlocator("//HDFC//otpField")).sendKeys(propertyReader.readproperty(hdfc_otp));
//        webDriver.Clickon(webDriver.getwebelement(getButtonXpath("Submit")));
//    }
//    @Given("^Verify Logged in Page$")
//    public void verifyUserIsAtHomePage()
//    {
//        webDriver.VerifyTitle("MyCards Staging");
//
//    }
//
//    @Given("^Add Credit Card with Last digits as \"([^\"]*)\"$")
//    public void addCreditCard(String last4Digit) throws Throwable
//    {
//        webDriver.Clickon(webDriver.getwebelement(getButtonXpath("Add")));
//        webDriver.Clickon(webDriver.getwebelement(getButtonXpath("Credit Card")));
//        webDriver.Clickon(webDriver.getwebelement(getButtonXpath("Next")));
//        char digit[] = last4Digit.toCharArray();
//        int i=0;
//        //webDriver.waitForElementToBeClickable(hdfc_Locators.getlocator("//HDFC//otpField"));
//        for (WebElement el: webDriver.getWebElements(hdfc_Locators.getlocator("//HDFC//otpField"))) {
//            if (i < 4)
//                webDriver.SendKeys(el, String.valueOf(digit[i]));
//            i++;
//
//            Thread.sleep(100);
//        }
///*
//        webDriver.sendKeys(webDriver.getWebElement(hdfc_Locators.getlocator("//HDFC//ddField")), endDate.split("/")[0]);
//        webDriver.sendKeys(webDriver.getWebElement(hdfc_Locators.getlocator("//HDFC//mmField")), endDate.split("/")[1]);
//        webDriver.sendKeys(webDriver.getWebElement(hdfc_Locators.getlocator("//HDFC//yearField")), endDate.split("/")[2]);
//*/
//        webDriver.Clickon(webDriver.getwebelement(getButtonXpath("Add")));
//        webDriver.Clickon(webDriver.getwebelement(getButtonXpath("Done")));
//    }
//    @Given("^I am on the Homepage of Google$")
//    public void SearchTesting() throws Throwable
//    {
//        //webDriver.GetURL("https://facebook.com/");
//Thread.sleep(10000);
//        System.out.println("This method used in TDD");
//        System.out.println(webDriver.GetTitle());
//        webDriver.VerifyTitle("Google");
//        Log.report("Verify Page Title as Google");
//
//        //Log.ReportAccessbility();
//        Log.report("Run the Accessibility test on Page");
//
//    }
//
//    @Given("^I enter the \"([^\"]*)\" into Search box$")
//    public void EnterSerchKey(String s) throws Throwable {
//        //webDriver.GetURL("https://facebook.com/");
//        //Thread.sleep(10000);
//        System.out.println("This method used in TDD");
//        System.out.println(webDriver.GetTitle());
//        webDriver.SendKeys(webDriver.getwebelement("//*[@name='q']"), s);
//        Log.report("Step: Search Keyword Entered Successfully as :<b>"+s+"</b>");
//        //Reporter.addStepLog( "Step: Search Keyword Entered Successfully as :<b>"+s+"</b>");
//
//        //DriverInstance.Run_AccessibilityTest();
//        //Log.ReportAccessbility();
//    }
//    @Given("^Click on Suggestion \"([^\"]*)\" from Suggestion list$")
//    public void Click_on_Suggestion(String s) throws Throwable
//    {
//        //webDriver.GetURL("https://facebook.com/");
//        //Thread.sleep(10000);
//        System.out.println("This method used in TDD");
//        System.out.println(webDriver.GetTitle());
//        webDriver.VerifyTitle("Google");
//
//        webDriver.Clickon(webDriver.getwebelement("//*[contains(text(),'"+s.toLowerCase()+"')]"));
//        Log.report("Step: Clicked on the Respective Suggestion");
//
//        //Reporter.addStepLog("Step: Clicked on the Respective Suggestion");
//        //DriverInstance.Run_AccessibilityTest();
//        //Log.ReportAccessbility();
//
//    }
//    @Given("^Verify that the Search result diplayed result as \"([^\"]*)\"$")
//    public void VerifySearchresult(String s) throws Throwable
//    {
//
//        webDriver.VerifyTitle("Google");
//       // webDriver.Clickon(webDriver.getwebelement("//h3/span[contains(text(),'"+s+"')]"));
//        webDriver.VerifyText(webDriver.getwebelement("//h3"),s);
//        //ExtentTestManager.getTest().log(LogStatus.PASS, " Step: Verified the Search result");
//        //Reporter.addStepLog("Step: Verified the Search result");
//        Log.report("Step: Verified the Search result");
//        //DriverInstance.Run_AccessibilityTest();
//        //Log.ReportAccessbility();
//    }
//
//    public void VerifyPageLoaded() throws InterruptedException, IOException
//    {
//        webDriver.isElementPresent("//*[@name='q']");
//        Log.report("Step: Verified the Element Present with Locator //*[@name='q']");
//
//    }
//
//    public String getButtonXpath(String buttonText) throws DocumentException, InterruptedException {
//        Thread.sleep(1000);
//        return hdfc_Locators.getlocator("//HDFC//buttonXpath").replace("{BUTTON_TEXT}", buttonText);
//    }
//}
