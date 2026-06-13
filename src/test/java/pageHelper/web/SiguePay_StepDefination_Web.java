package pageHelper.web;

import com.cucumber.listener.Reporter;
import com.google.common.base.Verify;
import core.baseDriverHelper;
import core.mobileDriver;
import core.mobileHelper;
import core.webHelper;
import cucumber.api.DataTable;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import io.appium.java_client.MobileBy;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageHelper.bddDriver;
import utils.DataReader;

import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;

public class SiguePay_StepDefination_Web {
    public webHelper webDriver;
    private bddDriver DriverInstance;

    public SiguePay_StepDefination_Web(bddDriver contextSteps) throws Exception {
        this.DriverInstance = contextSteps;

        System.out.println(this.DriverInstance);
        webDriver=new baseDriverHelper(DriverInstance.getWebDriver());
    }


    @When("^I Clicked on \"([^\"]*)\" in web$")
    public void i_Clicked_on(String arg1) throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        //throw new PendingException();
        //Read the locator from the from Json Locator and Click
        Thread.sleep(5000);
        webDriver.Clickon(webDriver.getwebelement(returnlocator(arg1)));

    }

    @When("^Select the Reasone for transfer$")
    public void i_Clicked_on_Reson() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        //throw new PendingException();
        //Read the locator from the from Json Locator and Click
        Thread.sleep(5000);
        webDriver.Clickon(webDriver.getwebelement("//*[@id='mat-input-21']"));
        webDriver.Clickon(webDriver.getwebelement("//*[@id=\"mat-dialog-1\"]/sp-dialog/div[2]/listselectiondialog/generic-list-picker/sp-list/sp-list-item[1]"));
        webDriver.Clickon(webDriver.getwebelement("//*[@id='content']/send-money-view/sp-send-money/sp-card/mat-card/additional-info/form/button"));

    }
    @Then("^\"([^\"]*)\" Page Getting Displayed in web$")
    public void page_Getting_Displayed(String arg1) throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        //Read the locator from the from Json Locator for Page Verifier and ClickAssert.assertTrue(mobileDriver.getMobileelement(returnlocator(arg1+"_page_verifier")).isDisplayed());
        //Thread.sleep(10000);

            Assert.assertTrue(webDriver.isElementPresent(returnlocator(arg1+"_page_verifier")),arg1+ "Should be displayed but not displyed on screen");

    }

    @Given("^I Enter \"([^\"]*)\" into \"([^\"]*)\" field in Web$")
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
        Thread.sleep(5000);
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
        }
        webDriver.SendKeys(webDriver.getwebelement(returnlocator(locator)),value);
        //Thread.sleep(1000);
    }

//    @Then("^I Scroll to skip the Offer Option$")
//    public void i_Scroll_to_skip_the_Offer_Option() throws Throwable {
//        // Write code here that turns the phrase above into concrete actions
//        TouchActions action = new TouchActions(DriverInstance.getMobileDriver());
//        action.scroll(mobileDriver.getMobileelement(returnlocator("Popup_To_scroll")), 10, 100);
//        action.perform();
//
//
//    }
//
    @Given("^I selected First contact to send the money in web$")
    public void i_selected_First_contact_to_send_the_money() throws Throwable {
        // Write code here that turns the phrase above into concrete actions

            i_Clicked_on("FirstContact");


    }
//
//
//    @Then("^Money Calculated according to the Selected recipient country currency$")
//    public void money_Calculated_according_to_the_Selected_recipient_country_currency() throws Throwable {
//        // Write code here that turns the phrase above into concrete actions
//        Thread.sleep(9000);
//        String OriginCurrency=mobileDriver.getMobileelement(returnlocator("Orgin_Currency")).getText();
//        DriverInstance.setOriginCurrency(OriginCurrency);
//        System.out.println("Origin Currency"+OriginCurrency);
//        //Get Country
//        String reciepent_Country=mobileDriver.getMobileelement(returnlocator("Country")).getText();
//        //Verify Currency
//        System.out.println("Res Country"+reciepent_Country);
//        String recipentCurrency=mobileDriver.getMobileelement(returnlocator("Recipent_Currency")).getText();
//        DriverInstance.setRecivedCurrency(recipentCurrency);
//        System.out.println("Res Currency"+recipentCurrency);
//        VerifyCurrency(reciepent_Country,recipentCurrency);
//        //Get Exchange Rate
//
//        String ExchangeRate=mobileDriver.getMobileelement(returnlocator("ExchangeRate")).getText();
//        System.out.println("Exchange Rate"+ExchangeRate);
//        String pattern = "1 "+OriginCurrency+" = .* "+recipentCurrency;
//        try{
//            Assert.assertTrue(Pattern.matches(pattern, ExchangeRate));}
//        catch (Exception e)
//        {
//            String sourcePath = "data:image/png;base64,"+((TakesScreenshot)DriverInstance.getMobileDriver()).
//                    getScreenshotAs(OutputType.BASE64);
//            Reporter.addScreenCaptureFromPath(sourcePath);
//            Reporter.addStepLog("Assertion Failed due to "+e.getMessage());
//            Reporter.addStepLog("<table><tr>");
//            Reporter.addStepLog("<td>"+pattern+" Should be displayed but displayed"+ExchangeRate+"</td></tr></table>");
//
//        }
//        catch (AssertionError e)
//        {
//            String sourcePath = "data:image/png;base64,"+((TakesScreenshot)DriverInstance.getMobileDriver()).
//                    getScreenshotAs(OutputType.BASE64);
//            Reporter.addScreenCaptureFromPath(sourcePath);
//            Reporter.addStepLog("Assertion Failed due to "+e.getMessage());
//            Reporter.addStepLog("<table><tr>");
//            Reporter.addStepLog("<td>"+pattern+" Should be displayed but displayed"+ExchangeRate+"</td></tr></table>");
//
//        }
//
//
//        Double ExchgeRate=Double.parseDouble(ExchangeRate.substring(ExchangeRate.lastIndexOf("=")+1,ExchangeRate.lastIndexOf(" ")).trim());
//        //Get Transfer Fees
//        String TransferFees=mobileDriver.getMobileelement(returnlocator("Transfer_Fee")).getText();
//        System.out.println("Transfer Fees"+TransferFees);
//        DriverInstance.setTransferFees(TransferFees.replace("USD","").trim());
//        Double TrnsFees=Double.parseDouble(TransferFees.replace("USD","").trim());
//
//        String AmounenteredtoTrasnfer=DriverInstance.getAmouttosend();
//        System.out.println("Amount to be transfer"+AmounenteredtoTrasnfer);
//        Double TrasnferAmmount=Double.parseDouble(AmounenteredtoTrasnfer);
//        Double CalculatedAmount=TrasnferAmmount*ExchgeRate;
//        DriverInstance.setAmouttorecieved(String.format("%.2f",CalculatedAmount));
//        PerformAssertion(CalculatedAmount.toString(), mobileDriver.getMobileelement(returnlocator("Converted_Money")).getText(),"equals");
//        PerformAssertion(VerifyTransferFees(reciepent_Country),TransferFees,"equals");
//        // Minus Transfer Fees
//        // Varify The Actual money Transfered
//
//    }
//
//    @Then("^Total Amount Get included transfer fees$")
//    public void total_Amount_Get_included_transfer_fees() throws Throwable {
//        // Write code here that turns the phrase above into concrete actions
//        System.out.println("Needs to impliment");
//    }
//
//
//    @Then("^Verify below Details getting displayed$")
//    public void confirmation_Page_with_the_below_Details_getting_displayed(DataTable arg1) throws Throwable {
//        // Write code here that turns the phrase above into concrete actions
//        // For automatic transformation, change DataTable to one of
//        // List<YourType>, List<List<E>>, List<Map<K,V>> or Map<K,V>.
//        // E,K,V must be a scalar (String, Integer, Date, enum etc)
//        List<Map<String,String>> data=arg1.asMaps(String.class,String.class);
//       //|Transfer_Amount|Transfer_Fees|Other_Transfer_Fee|TransFer_Taxes|
//           //     Total_Amount_Received|Exchange_Rate|
//           //     Foreign_Transfer_Amount|Foreign_Fees|Foreign_Tax|Total_To_Recipient|
//
//        String Transfer_Amount= data.get(0).get("Transfer Amount");
//        String Transfer_Fees= data.get(0).get("Transfer Fees");
//        String Other_Transfer_Fee= data.get(0).get("Other Transfer Fee");
//        String TransFer_Taxes= data.get(0).get("TransFer Taxes");
//        String Total_Amount_Received= data.get(0).get("Total Amount Received");
//        String Exchange_Rate= data.get(0).get("Exchange Rate");
//        String Foreign_Transfer_Amount= data.get(0).get("Foreign Transfer Amount");
//        String Foreign_Fees= data.get(0).get("Foreign Fees");
//        String Foreign_Tax= data.get(0).get("Foreign Tax");
//        String Total_To_Recipient= data.get(0).get("Total To Recipient");
//        Thread.sleep(8000);
//
//        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Transfer_Amount")).getText(), DriverInstance.getAmouttosend()+" "+DriverInstance.getOriginCurrency(),"equals");
//        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Transfer_Fees")).getText(),DriverInstance.getTransferFees()+" "+DriverInstance.getOriginCurrency(),"equals");
//        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Other_Transfer_Fee")).getText(),Other_Transfer_Fee,"equals");
//        PerformAssertion(mobileDriver.getMobileelement(returnlocator("TransFer_Taxes")).getText(),TransFer_Taxes,"equals");
//        Double TotlaAmount= Double.parseDouble(DriverInstance.getAmouttosend())+Double.parseDouble(DriverInstance.getTransferFees());
//        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Total_Amount_Received")).getText(), TotlaAmount+" "+DriverInstance.getOriginCurrency(),"equals");
//
//        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Exchange_Rate")).getText(),Exchange_Rate,"equals");
//        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Foreign_Transfer_Amount")).getText(), DriverInstance.getAmouttorecieved() + " " + DriverInstance.getRecivedCurrency(),"equals");
//
//
//        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Foreign_Fees")).getText(),Foreign_Fees,"equals");
//        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Foreign_Tax")).getText(),Foreign_Tax,"equals");
//        WebElement element = DriverInstance.getMobileDriver().findElement(MobileBy.AndroidUIAutomator(
//                "new UiScrollable(new UiSelector().resourceId(\"com.sigue.siguepay.UAT:id/scrollView\")).getChildByText("
//                        + "new UiSelector().className(\"android.widget.TextView\"), \"Total To Recipient\")"));
//
//        element.click();
//        PerformAssertion(mobileDriver.getMobileelement(returnlocator("Total_To_Recipient")).getText(),DriverInstance.getAmouttorecieved()+" "+DriverInstance.getRecivedCurrency(),"equals");
//
//
//    }
//
    @Given("^I select the Confirmation check Box in web$")
    public void i_select_the_Confirmation_check_Box() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
//        String scrollElement = "new UiScrollable(new UiSelector().scrollable(true).instance(0)).scrollIntoView(new UiSelector().text(\"Confirm\").instance(0))";
//        mobileDriver.getMobileelement(scrollElement);
        i_Clicked_on("Checkbox");
    }
//
    @Then("^Verify the success message in web$")
    public void verify_the_success_message() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        //Thread.sleep(90000);
        Assert.assertTrue(webDriver.isElementPresent(returnlocator("Confirmation")),"Order Reference Number be Displayed which it's not available on the Screen");
            }

    @Then("^Verify the success message in web Failed case$")
    public void verify_the_success_message_Failed() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        //Thread.sleep(90000);
        Assert.assertTrue(webDriver.isElementPresent(returnlocator("Confirmation_Failed")),"Order Reference Number be Displayed which it's not available on the Screen");
    }
    @When("^I Clicked on \"([^\"]*)\" button$")
    public void i_Clicked_on_button(String arg1) throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        //throw new PendingException();
        //Read the locator from the from Json Locator and Click
        //Thread.sleep(5000);
        Thread.sleep(5000);
        if(webDriver.isElementPresent(returnlocator("Nothanks"))) {
            webDriver.Clickon(webDriver.getwebelement(returnlocator("Nothanks")));

        }
    }

//

    @Then("^SiguePay reference number get generated in web$")
    public void siguepay_reference_number_get_generated() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        String reference_number=webDriver.getwebelement(returnlocator("WebRefferencenumber")).getText();
        Reporter.addStepLog("Order Reference :"+reference_number);
    }
//
    public String returnlocator(String Key) throws IOException, ParseException {
        JSONParser jsonParser = new JSONParser();
        JSONObject jsonObject = (JSONObject) jsonParser.parse(new FileReader(System.getProperty ("user.dir")+"/src/test/resources/locators/"+"Locators.json"));
        System.out.println(Key.replace(" ","_"));
        System.out.println((String) jsonObject.get(Key.replace(" ","_")));
        return  (String) jsonObject.get(Key.replace(" ","_"));
    }
//    public void VerifyCurrency(String Country,String Currency) throws IOException, ParseException {
//        Map<String,String> CurrecyMapper=new HashMap<>();
//        CurrecyMapper.put("Pakistan","PKR");
//        CurrecyMapper.put("India","INR");
//        CurrecyMapper.put("Maxico","MXN");
//        PerformAssertion(CurrecyMapper.get(Country),Currency,"equals");
//
//    }
//
//    public String VerifyTransferFees(String Country) throws IOException, ParseException {
//        Map<String,String> CurrecyMapper=new HashMap<>();
//        CurrecyMapper.put("Pakistan","5.00 USD");
//        CurrecyMapper.put("India","3.99 USD");
//        CurrecyMapper.put("Maxico","4.05 USD");
//        return CurrecyMapper.get(Country);
//    }
//
//    public void PerformAssertion(Object Expected,Object Actual,String type) throws IOException, ParseException {
//        switch (type)
//        {
//            case "equals":
//            {
//                try{
//                    System.out.println(Expected.toString()+" VS "+Actual.toString());
//                    Assert.assertEquals(Expected.toString(),Actual.toString());
//                }
//                catch (AssertionError e)
//                {
//                    String sourcePath = "data:image/png;base64,"+((TakesScreenshot)DriverInstance.getMobileDriver()).
//                            getScreenshotAs(OutputType.BASE64);
//                    Reporter.addScreenCaptureFromPath(sourcePath);
//                    Reporter.addStepLog("Assertion Failed due to"+e.getMessage());
//                    Reporter.addStepLog("<table style='color:red;'><tr><td><b>Expected</b></td><td><b>Actual</b></td></tr><tr>");
//                    Reporter.addStepLog("<td>"+Expected+"</td><td>"+Actual+"</td></tr></table>");
//
//                }
//                catch (Exception e)
//                {
//                   String sourcePath = "data:image/png;base64,"+((TakesScreenshot)DriverInstance.getMobileDriver()).
//                            getScreenshotAs(OutputType.BASE64);
//                    Reporter.addScreenCaptureFromPath(sourcePath);
//                    Reporter.addStepLog("Assertion Failed due to"+e.getMessage());
//                    Reporter.addStepLog("<table style='color:red;'><tr><td><b>Expected</b></td><td><b>Actual</b></td></tr><tr>");
//                    Reporter.addStepLog("<td>"+Expected+"</td><td>"+Actual+"</td></tr></table>");
//
//                }
//                break;
//            }
//
//            case "partial":
//            {
//                try{
//                    Assert.assertTrue(Actual.toString().contains(Expected.toString()));
//                }
//                catch (AssertionError e)
//                {
//                    Reporter.addStepLog("Assertion Failed due to"+e.getMessage());
//                    Reporter.addStepLog("<table style='color:red;'><tr><td><b>Expected</b></td><td><b>Actual</b></td></tr><tr>");
//                    Reporter.addStepLog("<td>"+Expected.toString()+"</td><td>"+Actual.toString()+"</td></tr></table>");
//                    String sourcePath = "data:image/png;base64,"+((TakesScreenshot)DriverInstance.getMobileDriver()).
//                            getScreenshotAs(OutputType.BASE64);;
//                    Reporter.addScreenCaptureFromPath(sourcePath);
//                }
//                catch (Exception e)
//                {
//                    String sourcePath = "data:image/png;base64,"+((TakesScreenshot)DriverInstance.getMobileDriver()).
//                            getScreenshotAs(OutputType.BASE64);
//                    Reporter.addScreenCaptureFromPath(sourcePath);
//                    Reporter.addStepLog("Assertion Failed due to"+e.getMessage());
//                    Reporter.addStepLog("<table style='color:red;'><tr><td><b>Expected</b></td><td><b>Actual</b></td></tr><tr>");
//                    Reporter.addStepLog("<td>"+Expected+"</td><td>"+Actual+"</td></tr></table>");
//
//                }
//                break;
//            }
//            case "pattern":
//            {
//                try{
//                    Assert.assertTrue(Actual.toString().matches(Expected.toString()));
//                }
//                catch (AssertionError e)
//                {
//                    Reporter.addStepLog("Assertion Failed due to"+e.getMessage());
//                    Reporter.addStepLog("<table style='color:red;'><tr><td><b>Expected</b></td><td><b>Actual</b></td></tr><tr>");
//                    Reporter.addStepLog("<td>"+Expected.toString()+"</td><td>"+Actual.toString()+"</td></tr></table>");
//                    String sourcePath = "data:image/png;base64,"+((TakesScreenshot)DriverInstance.getMobileDriver()).
//                            getScreenshotAs(OutputType.BASE64);;
//                    Reporter.addScreenCaptureFromPath(sourcePath);
//                    Assert.fail();
//                }
//                catch (Exception e)
//                {
//                    String sourcePath = "data:image/png;base64,"+((TakesScreenshot)DriverInstance.getMobileDriver()).
//                            getScreenshotAs(OutputType.BASE64);
//                    Reporter.addScreenCaptureFromPath(sourcePath);
//                    Reporter.addStepLog("Assertion Failed due to"+e.getMessage());
//                    Reporter.addStepLog("<table style='color:red;'><tr><td><b>Expected</b></td><td><b>Actual</b></td></tr><tr>");
//                    Reporter.addStepLog("<td>"+Expected+"</td><td>"+Actual+"</td></tr></table>");
//
//                }
//                break;
//            }
//            default:
//            {
//                break;
//            }
//
//        }

    }





