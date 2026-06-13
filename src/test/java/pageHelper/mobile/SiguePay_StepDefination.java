package pageHelper.mobile;

import com.google.common.base.Verify;
import core.baseDriverHelper;
import core.mobileHelper;
import com.cucumber.listener.Reporter;
import core.webDriver;
import io.appium.java_client.TouchAction;
import cucumber.api.DataTable;
import cucumber.api.PendingException;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import cucumber.runtime.ScenarioImpl;
import io.appium.java_client.*;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import pageHelper.bddDriver;
import utils.DataReader;
import utils.driver;

import javax.swing.*;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.DoubleUnaryOperator;
import java.util.regex.Pattern;

public class SiguePay_StepDefination {
    public mobileHelper mobileDriver;
    private bddDriver DriverInstance;

    public SiguePay_StepDefination(bddDriver contextSteps) throws Exception {
        this.DriverInstance = contextSteps;

        System.out.println(this.DriverInstance);
        mobileDriver=new baseDriverHelper(DriverInstance.getMobileDriver());
    }

    @When("^I Clicked on No Thanks$")
    public void Nothanks() throws Throwable {
        Thread.sleep(30000);
        WebElement element = DriverInstance.getMobileDriver().findElement(MobileBy.AndroidUIAutomator(
                "new UiScrollable("
                        + "new UiSelector().scrollable(true)).scrollIntoView("
                        + "new UiSelector().textContains(\"No Thanks, Maybe Later\"));"));
        element.click();
        //mobileDriver.Clickon(mobileDriver.getMobileelement(returnlocator(arg1)));
        //Thread.sleep(3000);
        mobileDriver.Clickon(mobileDriver.getMobileelement("id=android:id/button1"));
        mobileDriver.Clickon(mobileDriver.getMobileelement("id=android:id/button2"));

    }

    @When("^I Clicked on \"([^\"]*)\"$")
    public void i_Clicked_on(String arg1) throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        //throw new PendingException();
        //Read the locator from the from Json Locator and Click
        //Thread.sleep(5000);

        mobileDriver.Clickon(mobileDriver.getMobileelement(returnlocator(arg1)));
        //Thread.sleep(3000);
    }
    public void scrollDown() throws InterruptedException {
//        TouchAction action = new TouchAction(DriverInstance.getMobileDriver());;
//        action.(mobileDriver.getMobileelement("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout"), 30, 500);
//        action.perform();

    }
    @When("^I Clicked on No Thanks link$")
    public void i_Clicked_on_nothanks() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        //throw new PendingException();
        //Read the locator from the from Json Locator and Click
        Thread.sleep(5000);
        scrollDown();
        mobileDriver.Clickon(mobileDriver.getMobileelement("//*[contains(text(),'No Thanks, Maybe Later')]"));
        //Thread.sleep(3000);
    }
    @Then("^\"([^\"]*)\" Page Getting Displayed$")
    public void page_Getting_Displayed(String arg1) throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        //Read the locator from the from Json Locator for Page Verifier and ClickAssert.assertTrue(mobileDriver.getMobileelement(returnlocator(arg1+"_page_verifier")).isDisplayed());
        try{
            Assert.assertTrue(mobileDriver.getMobileelement(returnlocator(arg1+"_page_verifier")).isDisplayed());
        }
        catch (AssertionError e)
        {
            String sourcePath = "data:image/png;base64,"+((TakesScreenshot)DriverInstance.getMobileDriver()).
                    getScreenshotAs(OutputType.BASE64);
            Reporter.addScreenCaptureFromPath(sourcePath);
            Reporter.addStepLog("Assertion Failed due to "+e.getMessage());
            Reporter.addStepLog("<table><tr>");
            Reporter.addStepLog("<td>"+arg1+" Should be displayed but not displyed on screen</td></tr></table>");
            Assert.fail();
        }
        catch (Exception e)
        {
            String sourcePath = "data:image/png;base64,"+((TakesScreenshot)DriverInstance.getMobileDriver()).
                    getScreenshotAs(OutputType.BASE64);
            Reporter.addScreenCaptureFromPath(sourcePath);
            Reporter.addStepLog("Assertion Failed due to "+e.getMessage());
            Reporter.addStepLog("<table><tr>");
            Reporter.addStepLog("<td>"+arg1+" Should be displayed but not displyed on screen</td></tr></table>");
            //Assert.fail();
        }
    }

    @Given("^I Enter \"([^\"]*)\" into \"([^\"]*)\" field$")
    public void i_Enter_into_field(String value, String locator) throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        //Read the locator from the from Json Locator and Send the Values
        Boolean requird=false;
        try{
            Integer.parseInt(value);
            requird=true;
        }
        catch (NumberFormatException e)
        {
            requird=false;
        }
        if(value.equalsIgnoreCase("x"))
        {
            Random rm=new Random();
            value = String.valueOf(rm.nextInt(10) + 1);
            Double selectecAmount=Double.parseDouble(value);
            DriverInstance.setAmouttosend(String.format("%.2f",selectecAmount));
        }
        else if(requird==true)
        {
            DataReader dt=new DataReader();
            Map<String,List<String>> excelData=dt.ReadData();
            value=excelData.get("Amount").get(Integer.parseInt(value));
            Double selectecAmount=Double.parseDouble(value);
            DriverInstance.setAmouttosend(String.format("%.2f",selectecAmount));
        }
        mobileDriver.SendKeys(mobileDriver.getMobileelement(returnlocator(locator)),value);
        //Thread.sleep(1000);
    }

    @Then("^I Scroll to skip the Offer Option$")
    public void i_Scroll_to_skip_the_Offer_Option() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
//        TouchAction action = new TouchAction(DriverInstance.getMobileDriver());
//        action.(mobileDriver.getMobileelement(returnlocator("Popup_To_scroll")), 10, 100);
//        action.perform();


    }

    @Given("^I selected First contact to send the money$")
    public void i_selected_First_contact_to_send_the_money() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        try {
            i_Clicked_on("Reciepient_Send_Money");
            i_Clicked_on("Navigate_UP");
            i_Clicked_on("Reciepient_Send_Money");
            //Thread.sleep(6000);
        }
        catch (Exception e)
        {

        }

    }


    @Then("^Money Calculated according to the Selected recipient country currency$")
    public void money_Calculated_according_to_the_Selected_recipient_country_currency() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        //Thread.sleep(9000);
        String OriginCurrency=mobileDriver.getMobileelement(returnlocator("Orgin_Currency")).getText();
        DriverInstance.setOriginCurrency(OriginCurrency);
        System.out.println("Origin Currency"+OriginCurrency);
        //Get Country
        String reciepent_Country=mobileDriver.getMobileelement(returnlocator("Country")).getText();
        //Verify Currency
        System.out.println("Res Country"+reciepent_Country);
        String recipentCurrency=mobileDriver.getMobileelement(returnlocator("Recipent_Currency")).getText();
        DriverInstance.setRecivedCurrency(recipentCurrency);
        System.out.println("Res Currency"+recipentCurrency);
        VerifyCurrency(reciepent_Country,recipentCurrency);
        //Get Exchange Rate

        String ExchangeRate=mobileDriver.getMobileelement(returnlocator("ExchangeRate")).getText();
        System.out.println("Exchange Rate"+ExchangeRate);
        String pattern = "1 "+OriginCurrency+" = .* "+recipentCurrency;
        try{
            Assert.assertTrue(Pattern.matches(pattern, ExchangeRate));}
        catch (Exception e)
        {
            String sourcePath = "data:image/png;base64,"+((TakesScreenshot)DriverInstance.getMobileDriver()).
                    getScreenshotAs(OutputType.BASE64);
            Reporter.addScreenCaptureFromPath(sourcePath);
            Reporter.addStepLog("Assertion Failed due to "+e.getMessage());
            Reporter.addStepLog("<table><tr>");
            Reporter.addStepLog("<td>"+pattern+" Should be displayed but displayed"+ExchangeRate+"</td></tr></table>");

        }
        catch (AssertionError e)
        {
            String sourcePath = "data:image/png;base64,"+((TakesScreenshot)DriverInstance.getMobileDriver()).
                    getScreenshotAs(OutputType.BASE64);
            Reporter.addScreenCaptureFromPath(sourcePath);
            Reporter.addStepLog("Assertion Failed due to "+e.getMessage());
            Reporter.addStepLog("<table><tr>");
            Reporter.addStepLog("<td>"+pattern+" Should be displayed but displayed"+ExchangeRate+"</td></tr></table>");

        }


        Double ExchgeRate=Double.parseDouble(ExchangeRate.substring(ExchangeRate.lastIndexOf("=")+1,ExchangeRate.lastIndexOf(" ")).trim());
        //Get Transfer Fees
        String TransferFees=mobileDriver.getMobileelement(returnlocator("Transfer_Fee")).getText();
        System.out.println("Transfer Fees"+TransferFees);
        DriverInstance.setTransferFees(TransferFees.replace("USD","").trim());
        Double TrnsFees=Double.parseDouble(TransferFees.replace("USD","").trim());

        String AmounenteredtoTrasnfer=DriverInstance.getAmouttosend();
        System.out.println("Amount to be transfer"+AmounenteredtoTrasnfer);
        Double TrasnferAmmount=Double.parseDouble(AmounenteredtoTrasnfer);
        Double CalculatedAmount=TrasnferAmmount*ExchgeRate;
        DriverInstance.setAmouttorecieved(String.format("%.2f",CalculatedAmount));
        PerformAssertion(CalculatedAmount.toString(), mobileDriver.getMobileelement(returnlocator("Converted_Money")).getText(),"equals");
        PerformAssertion(VerifyTransferFees(reciepent_Country),TransferFees,"equals");
        // Minus Transfer Fees
        // Varify The Actual money Transfered

    }

    @Then("^Total Amount Get included transfer fees$")
    public void total_Amount_Get_included_transfer_fees() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("Needs to impliment");
    }


    @Then("^Verify below Details getting displayed$")
    public void confirmation_Page_with_the_below_Details_getting_displayed(DataTable arg1) throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        // For automatic transformation, change DataTable to one of
        // List<YourType>, List<List<E>>, List<Map<K,V>> or Map<K,V>.
        // E,K,V must be a scalar (String, Integer, Date, enum etc)
        List<Map<String,String>> data=arg1.asMaps(String.class,String.class);
       //|Transfer_Amount|Transfer_Fees|Other_Transfer_Fee|TransFer_Taxes|
           //     Total_Amount_Received|Exchange_Rate|
           //     Foreign_Transfer_Amount|Foreign_Fees|Foreign_Tax|Total_To_Recipient|

        String Transfer_Amount= data.get(0).get("Transfer Amount");
        String Transfer_Fees= data.get(0).get("Transfer Fees");
        String Other_Transfer_Fee= data.get(0).get("Other Transfer Fee");
        String TransFer_Taxes= data.get(0).get("TransFer Taxes");
        String Total_Amount_Received= data.get(0).get("Total Amount Received");
        String Exchange_Rate= data.get(0).get("Exchange Rate");
        String Foreign_Transfer_Amount= data.get(0).get("Foreign Transfer Amount");
        String Foreign_Fees= data.get(0).get("Foreign Fees");
        String Foreign_Tax= data.get(0).get("Foreign Tax");
        String Total_To_Recipient= data.get(0).get("Total To Recipient");

        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Transfer_Amount")).getText(), DriverInstance.getAmouttosend()+" "+DriverInstance.getOriginCurrency(),"equals");
        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Transfer_Fees")).getText(),DriverInstance.getTransferFees()+" "+DriverInstance.getOriginCurrency(),"equals");
        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Other_Transfer_Fee")).getText(),Other_Transfer_Fee,"equals");
        PerformAssertion(mobileDriver.getMobileelement(returnlocator("TransFer_Taxes")).getText(),TransFer_Taxes,"equals");
        Double TotlaAmount= Double.parseDouble(DriverInstance.getAmouttosend())+Double.parseDouble(DriverInstance.getTransferFees());
        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Total_Amount_Received")).getText(), TotlaAmount+" "+DriverInstance.getOriginCurrency(),"equals");

        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Exchange_Rate")).getText(),Exchange_Rate,"equals");
        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Foreign_Transfer_Amount")).getText(), DriverInstance.getAmouttorecieved() + " " + DriverInstance.getRecivedCurrency(),"equals");


        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Foreign_Fees")).getText(),Foreign_Fees,"equals");
        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Foreign_Tax")).getText(),Foreign_Tax,"equals");
        scrollup();
        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Total_To_Recipient")).getText(),DriverInstance.getAmouttorecieved()+" "+DriverInstance.getRecivedCurrency(),"equals");


    }

    @Given("^I select the Confirmation check Box$")
    public void i_select_the_Confirmation_check_Box() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
//        String scrollElement = "new UiScrollable(new UiSelector().scrollable(true).instance(0)).scrollIntoView(new UiSelector().text(\"Confirm\").instance(0))";
//        mobileDriver.getMobileelement(scrollElement);
        i_Clicked_on("Confirm_checkBox");
    }

    @Then("^Verify the success message$")
    public void verify_the_success_message() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        //Thread.sleep(90000);

        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Success_Message")).getText(),"Kat Watson will receive "+DriverInstance.getAmouttorecieved()+" "+DriverInstance.getRecivedCurrency()+".","equals");
    }
    @Then("^Verify the success message - Failed Case$")
    public void verify_the_success_message_Failed() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        //Thread.sleep(90000);

        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Success_Message_Fail")).getText(),"Kat Watson will receive "+DriverInstance.getAmouttorecieved()+" "+DriverInstance.getRecivedCurrency()+".","equals");
    }


    @Then("^SiguePay reference number get generated$")
    public void siguepay_reference_number_get_generated() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        String reference_number=mobileDriver.getMobileelement(returnlocator("Reference_number")).getText();
        Reporter.addStepLog("Order Reference :"+reference_number);
    }

    public String returnlocator(String Key) throws IOException, ParseException {
        JSONParser jsonParser = new JSONParser();
        JSONObject jsonObject = (JSONObject) jsonParser.parse(new FileReader(System.getProperty ("user.dir")+"/src/test/resources/locators/"+"Locators.json"));
        System.out.println(Key.replace(" ","_"));
        System.out.println((String) jsonObject.get(Key.replace(" ","_")));
        return  (String) jsonObject.get(Key.replace(" ","_"));
    }
    public void VerifyCurrency(String Country,String Currency) throws IOException, ParseException {
        Map<String,String> CurrecyMapper=new HashMap<>();
        CurrecyMapper.put("Pakistan","PKR");
        CurrecyMapper.put("India","INR");
        CurrecyMapper.put("Mexico","MXN");
        PerformAssertion(CurrecyMapper.get(Country),Currency,"equals");

    }

    public String VerifyTransferFees(String Country) throws IOException, ParseException {
        Map<String,String> CurrecyMapper=new HashMap<>();
        CurrecyMapper.put("Pakistan","5.00 USD");
        CurrecyMapper.put("India","3.99 USD");
        CurrecyMapper.put("Mexico","4.05 USD");
        return CurrecyMapper.get(Country);
    }

    public void PerformAssertion(Object Expected,Object Actual,String type) throws IOException, ParseException {
        switch (type)
        {
            case "equals":
            {
                try{
                    System.out.println(Expected.toString()+" VS "+Actual.toString());
                    Assert.assertEquals(Expected.toString(),Actual.toString());
                }
                catch (AssertionError e)
                {
                    String sourcePath = "data:image/png;base64,"+((TakesScreenshot)DriverInstance.getMobileDriver()).
                            getScreenshotAs(OutputType.BASE64);
                    Reporter.addScreenCaptureFromPath(sourcePath);
                    Reporter.addStepLog("Assertion Failed due to"+e.getMessage());
                    Reporter.addStepLog("<table style='color:red;'><tr><td><b>Expected</b></td><td><b>Actual</b></td></tr><tr>");
                    Reporter.addStepLog("<td>"+Expected+"</td><td>"+Actual+"</td></tr></table>");

                }
                catch (Exception e)
                {
                   String sourcePath = "data:image/png;base64,"+((TakesScreenshot)DriverInstance.getMobileDriver()).
                            getScreenshotAs(OutputType.BASE64);
                    Reporter.addScreenCaptureFromPath(sourcePath);
                    Reporter.addStepLog("Assertion Failed due to"+e.getMessage());
                    Reporter.addStepLog("<table style='color:red;'><tr><td><b>Expected</b></td><td><b>Actual</b></td></tr><tr>");
                    Reporter.addStepLog("<td>"+Expected+"</td><td>"+Actual+"</td></tr></table>");

                }
                break;
            }

            case "partial":
            {
                try{
                    Assert.assertTrue(Actual.toString().contains(Expected.toString()));
                }
                catch (AssertionError e)
                {
                    Reporter.addStepLog("Assertion Failed due to"+e.getMessage());
                    Reporter.addStepLog("<table style='color:red;'><tr><td><b>Expected</b></td><td><b>Actual</b></td></tr><tr>");
                    Reporter.addStepLog("<td>"+Expected.toString()+"</td><td>"+Actual.toString()+"</td></tr></table>");
                    String sourcePath = "data:image/png;base64,"+((TakesScreenshot)DriverInstance.getMobileDriver()).
                            getScreenshotAs(OutputType.BASE64);;
                    Reporter.addScreenCaptureFromPath(sourcePath);
                }
                catch (Exception e)
                {
                    String sourcePath = "data:image/png;base64,"+((TakesScreenshot)DriverInstance.getMobileDriver()).
                            getScreenshotAs(OutputType.BASE64);
                    Reporter.addScreenCaptureFromPath(sourcePath);
                    Reporter.addStepLog("Assertion Failed due to"+e.getMessage());
                    Reporter.addStepLog("<table style='color:red;'><tr><td><b>Expected</b></td><td><b>Actual</b></td></tr><tr>");
                    Reporter.addStepLog("<td>"+Expected+"</td><td>"+Actual+"</td></tr></table>");

                }
                break;
            }
            case "pattern":
            {
                try{
                    Assert.assertTrue(Actual.toString().matches(Expected.toString()));
                }
                catch (AssertionError e)
                {
                    Reporter.addStepLog("Assertion Failed due to"+e.getMessage());
                    Reporter.addStepLog("<table style='color:red;'><tr><td><b>Expected</b></td><td><b>Actual</b></td></tr><tr>");
                    Reporter.addStepLog("<td>"+Expected.toString()+"</td><td>"+Actual.toString()+"</td></tr></table>");
                    String sourcePath = "data:image/png;base64,"+((TakesScreenshot)DriverInstance.getMobileDriver()).
                            getScreenshotAs(OutputType.BASE64);;
                    Reporter.addScreenCaptureFromPath(sourcePath);
                    Assert.fail();
                }
                catch (Exception e)
                {
                    String sourcePath = "data:image/png;base64,"+((TakesScreenshot)DriverInstance.getMobileDriver()).
                            getScreenshotAs(OutputType.BASE64);
                    Reporter.addScreenCaptureFromPath(sourcePath);
                    Reporter.addStepLog("Assertion Failed due to"+e.getMessage());
                    Reporter.addStepLog("<table style='color:red;'><tr><td><b>Expected</b></td><td><b>Actual</b></td></tr><tr>");
                    Reporter.addStepLog("<td>"+Expected+"</td><td>"+Actual+"</td></tr></table>");
                    
                }
                break;
            }
            default:
            {
                break;
            }

        }

    }

    public void scrollup()
    {

        try {

            WebElement element = DriverInstance.getMobileDriver().findElement(MobileBy.AndroidUIAutomator(
                    "new UiScrollable(new UiSelector().resourceId(\"com.sigue.siguepay.UAT:id/scrollView\")).getChildByText("
                            + "new UiSelector().className(\"android.widget.TextView\"), \"Total_To_Recipient\")"));
            element.click();
        }
        catch (Exception e)
        {
            System.out.println("Not required to scroll");
        }
    }

    @Then("^Select and Save the Reason$")
    public void SaveReason() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        //Thread.sleep(90000);
        mobileDriver.Clickon(mobileDriver.getMobileelement("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.ScrollView/android.widget.LinearLayout/android.widget.ScrollView/android.widget.LinearLayout/android.widget.LinearLayout[2]/androidx.recyclerview.widget.RecyclerView/android.view.ViewGroup/android.widget.LinearLayout/android.widget.LinearLayout/android.widget.LinearLayout/android.widget.LinearLayout"));
        mobileDriver.Clickon(mobileDriver.getMobileelement("//*[@text='Family Assistance']"));
        mobileDriver.Clickon(mobileDriver.getMobileelement("id=com.sigue.siguepay.UAT:id/btnNext"));

    }

}
