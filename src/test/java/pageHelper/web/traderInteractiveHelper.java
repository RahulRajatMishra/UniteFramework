package pageHelper.web;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.LogStatus;


import Reporter.ExtentTestManager;
import core.baseDriverHelper;
import core.webHelper;
import utils.DataReader;

public class traderInteractiveHelper {
    public  webHelper webDriver;

    public traderInteractiveHelper(WebDriver driver)
    {
        webDriver=new baseDriverHelper(driver);
    }

    public void navigateToApplication(String URL) throws Exception
    {
        webDriver.GetURL(URL);
        Thread.sleep(8000);
        System.out.println("Launching Application.....: "+URL);
        System.out.println(webDriver.GetTitle());
        // webDriver.VerifyTitle("Google");
        //webDriver.Clickon(webDriver.getwebelement("//*[contains(text(),'"+s.toLowerCase()+"')]"));
        ExtentTestManager.getTest().log(LogStatus.PASS, " Step: Application launched"+URL);
        WebElement locator = webDriver.getwebelement("//div[@class='optanon-alert-box-bg']//button[@title='OK']");
        if (locator.getText().equalsIgnoreCase("OK") == true) {
            webDriver.javascriptButtonClick(locator);
            Thread.sleep(2000);
            ExtentTestManager.getTest().log(LogStatus.PASS, " Step: Accept cookie pop up!");
        }
    }

    public void findMotorCycleByMake() throws InterruptedException, Exception {
        webDriver.Clickon(webDriver.getwebelement("//a[text()='Buy']"));
        ExtentTestManager.getTest().log(LogStatus.PASS, " Step: Clicked on Buy Menu");
        Thread.sleep(3000);
        webDriver.Clickon(webDriver.getwebelement("//a[text()=' Find Motorcycles by Make']"));
        ExtentTestManager.getTest().log(LogStatus.PASS, " Step: Clicked on Find Motorcycles by Make");
        Thread.sleep(3000);
    }

    public void selectMake(String make) throws InterruptedException, Exception {
        Thread.sleep(3000);
        webDriver.Clickon(webDriver.getwebelement("//a[text()=' " + make + " ']"));
        ExtentTestManager.getTest().log(LogStatus.PASS, " Step: Clicked on Make "+make);

    }

    public void validateMakeSelected() throws InterruptedException {
        String text=webDriver.getText("//div[text()=' Make ']//following-sibling::span");
        System.out.println("Make on result page is"+text);
        Assert.assertEquals(text, "- SELECTED");
        ExtentTestManager.getTest().log(LogStatus.PASS, " Step: Validate on Search Result Page Make filter is "+text);
        Thread.sleep(3000);Thread.sleep(3000);
    }

    public void selectListedModel() throws InterruptedException, Exception {
        webDriver.Clickon(webDriver.getwebelement("(//h3[contains(text(),'BMW')])[3]"));
        Thread.sleep(4000);
        ExtentTestManager.getTest().log(LogStatus.PASS, " Step: Clicked on Listed Model ");
    }

    public void validateAdsOnPage() throws InterruptedException {
        Thread.sleep(6000);
        String AdsList=webDriver.getAdsOnPage("//img[@class='img_ad']");
        String AdsData[] = AdsList.split(" ");
        if(AdsData[0]==null) {
            ExtentTestManager.getTest().log(LogStatus.FAIL, "Ads are not loaded on Page");
        }else
            ExtentTestManager.getTest().log(LogStatus.PASS, " Step: Ad source URL is "+AdsData[0]);
        ExtentTestManager.getTest().log(LogStatus.PASS, " Step: Ad Width on Page is "+AdsData[1]);
        ExtentTestManager.getTest().log(LogStatus.PASS, " Step: Ad height on page is "+AdsData[2]);
    }

    public void validateDataTrackOnResearchPage() throws InterruptedException, Exception {
        Thread.sleep(3000);
        webDriver.Clickon(webDriver.getwebelement("//a[text()='Research']"));
        Thread.sleep(3000);
        ExtentTestManager.getTest().log(LogStatus.PASS, "Navigate to Research Page ");
        Boolean t=webDriver.validateDataTrackResearchPage();
        if(t==true) {
            ExtentTestManager.getTest().log(LogStatus.PASS, "Step: Leading And Trailing Space is not present with data-track on Research Page");
        }
    }

}