package pageHelper;

import com.relevantcodes.extentreports.LogStatus;
import core.*;
import cucumber.api.java.en.Given;
import cucumber.runtime.java.StepDefAnnotation;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.windows.WindowsDriver;
import io.github.sridharbandi.Accessibility;
import io.github.sridharbandi.AccessibilityRunner;
import io.github.sridharbandi.util.Standard;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.io.SAXReader;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.Parameters;
import org.xml.sax.SAXException;
import org.zaproxy.clientapi.core.ClientApi;
import utils.PropertyReader;
import utils.Rally_Updator;

import java.io.*;
import java.lang.annotation.Target;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.xml.DOMConfigurator;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.cucumber.listener.Reporter;

import cucumber.api.Scenario;
import cucumber.api.java.After;
import cucumber.api.java.Before;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import org.apache.commons.io.FileUtils;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
public class bddDriver
{
	public static int  itr;
	public static boolean  Accessibilityflag;
	PropertyReader pr=new PropertyReader();
	public static AccessibilityRunner accessibilityRunner ;
	public static ThreadLocal<String> TestName= new InheritableThreadLocal<>();
	public static final ThreadLocal<WebDriver> WEB_DRIVER_THREAD_LOCAL = new InheritableThreadLocal<>();
	public static final ThreadLocal<RequestSpecification> API_DRIVER_THREAD_LOCAL = new InheritableThreadLocal<>();
	public static final ThreadLocal<Response> API_RESPONCE_THREAD_LOCAL = new InheritableThreadLocal<>();
	public static final ThreadLocal<String> Message = new InheritableThreadLocal<>();
	public static ThreadLocal<String> order_id=new InheritableThreadLocal<>();
	public static ThreadLocal<String> dateprovided=new InheritableThreadLocal<>();
	public static ThreadLocal<String> timestamp=new InheritableThreadLocal<>();
	public static ThreadLocal<String> OrderLatestTransactionID=new InheritableThreadLocal<>();
	public static final ThreadLocal<WindowsDriver> DESKTOP_DRIVER_THREAD_LOCAL = new InheritableThreadLocal<>();
	public static final ThreadLocal<AppiumDriver> MOBILE_DRIVER_THREAD_LOCAL = new InheritableThreadLocal<>();
	public static final ThreadLocal<ClientApi> ZAP_CANNER_THREAD_LOCAL = new InheritableThreadLocal<>();
	public static ThreadLocal<String> amounttotransfer=new InheritableThreadLocal<>();
	public static ThreadLocal<String> amounttoRecieve=new InheritableThreadLocal<>();
	public static ThreadLocal<String> transferFees=new InheritableThreadLocal<>();
	public static ThreadLocal<String> OriginCurrency=new InheritableThreadLocal<>();
	public static ThreadLocal<String> recivedCurrency=new InheritableThreadLocal<>();
	@Before("@API")
	public void APIsetup(Scenario s){
		apiDriver ApiDriver=new baseDriver();
		API_DRIVER_THREAD_LOCAL.set(ApiDriver.apiinit(""));
		API_RESPONCE_THREAD_LOCAL.set(null);
		
	}

	@Before("@WEB")
	public void Websetup(Scenario s) throws Exception{
		String browser=org.testng.Reporter.getCurrentTestResult().getTestContext().getCurrentXmlTest().getParameter("Browser");
		System.out.println(""+browser);
		webDriver webDriver=new baseDriver();
		boolean SecuryScan=Boolean.valueOf(pr.readproperty("SecurityScan"+browser));
		String app=pr.readproperty("application_url");
		WEB_DRIVER_THREAD_LOCAL.set(webDriver.webinit(browser, app, false,SecuryScan));
		try{
			ZAP_CANNER_THREAD_LOCAL.set(webDriver.ReturnZapScanner());
			System.out.println("Zap Scanner in Driver.java"+ZAP_CANNER_THREAD_LOCAL.get());

			ZAP_CANNER_THREAD_LOCAL.get().spider.scan("http://google.com", null, null, null, null);
		}
		catch(Exception e){
			System.out.println("No ZapCanner is not setup");

		}
		Accessibility.REPORT_PATH =  System.getProperty("user.dir")+"/target/cucumber-reports/SIT/Accessibility/Report";

		setcompliences();
		System.out.println(Accessibility.REPORT_PATH + "" +Accessibility.STANDARD);
		accessibilityRunner = new AccessibilityRunner(WEB_DRIVER_THREAD_LOCAL.get());
	}
	public void setcompliences() throws IOException {
		System.out.println("In Accessibilty Test for:"+pr.readproperty("Accessibility_Comp"));
		switch(pr.readproperty("Accessibility_Comp"))
		{
			case "WCAG2.0A":
			{
				Accessibility.STANDARD = Standard.WCAG2A;
				break;
			}
			case "WCAG2AA":
			{
				Accessibility.STANDARD = Standard.WCAG2AA;
				break;
			}
			case "Section508":
			{
				Accessibility.STANDARD = Standard.Section508;
				break;
			}
			case "WCAG2AAA":
			default:
			{
				Accessibility.STANDARD = Standard.WCAG2AAA;
				break;
			}
		}
	}
	@Before("@DESKTOP")
	public void Desktopsetup(Scenario s) throws Exception{

		System.out.println("Desktop Before method");
		String app=org.testng.Reporter.getCurrentTestResult().getTestContext().getCurrentXmlTest().getParameter("App");
		System.out.println(""+app);
		desktopDriver desktopDriver=new baseDriver();
		DESKTOP_DRIVER_THREAD_LOCAL.set(desktopDriver.desktopinit(app));

	}
	@Before("@MOBILE")
	public void Mobilesetup(Scenario s) throws Exception{

		mobileDriver mobileDriver=new baseDriver();
		String app=org.testng.Reporter.getCurrentTestResult().getTestContext().getCurrentXmlTest().getParameter("Mapp");
		String apppath=System.getProperty ("user.dir")+"/lib/"+app;
//		String apppath="Users/imacren/Downloads/"+app;
		String device=org.testng.Reporter.getCurrentTestResult().getTestContext().getCurrentXmlTest().getParameter("device");
		String version=org.testng.Reporter.getCurrentTestResult().getTestContext().getCurrentXmlTest().getParameter("version");
		String Automator=org.testng.Reporter.getCurrentTestResult().getTestContext().getCurrentXmlTest().getParameter("Automator");
		MOBILE_DRIVER_THREAD_LOCAL.set(mobileDriver.mobileinit(device,"","","Android",apppath));

			}
	@After("@WEB")
	public void TearDown(Scenario s) throws IOException{
	
		String TestCaseID=s.getSourceTagNames().iterator().next();
		if (s.isFailed()) {
			String sourcePath = "data:image/png;base64,"+((TakesScreenshot)WEB_DRIVER_THREAD_LOCAL.get()).
					getScreenshotAs(OutputType.BASE64);

			Reporter.addScreenCaptureFromPath(sourcePath);
			Rally_Updator rlu=new Rally_Updator();
			rlu.Create("QABuild", "413450412168", "Fail");
		}

		else
		{
			Rally_Updator rlu=new Rally_Updator();
			rlu.Create("QABuild", "413450412168", "Pass");
		}
		if(!(ZAP_CANNER_THREAD_LOCAL.get()==null))
		{
			String FILEPATH = "target/cucumber-reports/SIT/Security_Report.html";
			File file = new File(FILEPATH);
			try {

				// Initialize a pointer
				// in file using OutputStream
				OutputStream
						os
						= new FileOutputStream(file);

				// Starts writing the bytes in it
				os.write(ZAP_CANNER_THREAD_LOCAL.get().core.htmlreport());
				System.out.println("Successfully"
						+ " byte inserted");

				// Close the file
				os.close();
			}
			catch (Exception e) {
				System.out.println("Exception: " + e);
			}

			Reporter.addStepLog("<a href='Security_Report.html'>Please See the Detail of Security Scan by Clicking this link</a>");
			ZAP_CANNER_THREAD_LOCAL.set(null);
		}
		if(Accessibilityflag==true) {
			accessibilityRunner.generateHtmlReport();

			Reporter.addStepLog("<a href='Accessibility/Report/report/html/index.html'>Please See the Detail of Accessibility Scan by Clicking this link</a>");

		}
		Accessibilityflag=false;
		System.out.println("TestCaseID is"+s.getId());

		 WEB_DRIVER_THREAD_LOCAL.get().quit();
	}
	
	@After("@API")
	public void APITearDown(Scenario s) throws IOException{
		PropertyReader prpertyreader = new PropertyReader();
		if(!prpertyreader.readproperty("ENV").trim().equalsIgnoreCase("LOCAL"))
		{
			try {
				String TestCaseID=s.getId();
				System.out.println("TestCaseID is"+TestCaseID);
				TestCaseID=TestCaseID.split(";")[1];
				System.out.println("TestCaseID is"+TestCaseID);
				String[] TestSrings=TestCaseID.split("-");
				TestCaseID=TestSrings[TestSrings.length-1];
				System.out.println("TestCaseID is"+TestCaseID);
				 if (s.isFailed()) {
					 
				     Rally_Updator rlu=new Rally_Updator();
//				     rlu.Create("QABuild", TestCaseID, "Fail"); // UnComment when use in BT rally after configure
				 }
				 else
				 {
					 	Rally_Updator rlu=new Rally_Updator();
// 						rlu.Create("QABuild", TestCaseID, "Pass"); // UnComment when use in BT rally after configure
				 }

			} catch (Exception e) {
				// TODO: handle exception
				System.out.println("=> Test Result is not updated in the rally "+e.getMessage());
			}
		}				 
	}
	@After("@DESKTOP")
	public void DesktopTearDown(Scenario s) throws IOException{
		String TestCaseID=s.getSourceTagNames().iterator().next();
		//s.
		System.out.println("TestCaseID is"+s.getId());
		if (s.isFailed()) {
			String sourcePath = "data:image/png;base64,"+((TakesScreenshot)DESKTOP_DRIVER_THREAD_LOCAL.get()).
					getScreenshotAs(OutputType.BASE64);;
			Reporter.addScreenCaptureFromPath(sourcePath);
			Rally_Updator rlu=new Rally_Updator();
			rlu.Create("QABuild", "413450412168", "Fail");
		}

		else
		{
			Rally_Updator rlu=new Rally_Updator();
			rlu.Create("QABuild", "413450412168", "Pass");
		}
		DESKTOP_DRIVER_THREAD_LOCAL.get().quit();

	}

	@After("@MOBILE")
	public void MobileTearDown(Scenario s) throws IOException{
		String TestCaseID=s.getSourceTagNames().iterator().next();
		//s.
		System.out.println("TestCaseID is"+s.getId());
		if (s.isFailed()) {
			String sourcePath = "data:image/png;base64,"+((TakesScreenshot)MOBILE_DRIVER_THREAD_LOCAL.get()).
					getScreenshotAs(OutputType.BASE64);;
			Reporter.addScreenCaptureFromPath(sourcePath);
			Rally_Updator rlu=new Rally_Updator();
			rlu.Create("QABuild", "413450412168", "Fail");
		}

		else
		{
			Rally_Updator rlu=new Rally_Updator();
			rlu.Create("QABuild", "413450412168", "Pass");
		}
		MOBILE_DRIVER_THREAD_LOCAL.get().removeApp("com.sigue.siguepay.UAT");
		MOBILE_DRIVER_THREAD_LOCAL.get().quit();

	}
	
	@org.testng.annotations.BeforeSuite
	public void BeforeSuite(){
	itr=0;
	DOMConfigurator.configure("log4j.xml");
	}
	
	public static WebDriver getWebDriver(){
		return WEB_DRIVER_THREAD_LOCAL.get();
	}
	public static WindowsDriver getDesktopDriver(){
		return DESKTOP_DRIVER_THREAD_LOCAL.get();
	}
	public static AppiumDriver getMobileDriver(){
		return MOBILE_DRIVER_THREAD_LOCAL.get();
	}
	public RequestSpecification getApiDriver(){
		return API_DRIVER_THREAD_LOCAL.get();
	}
	public void setOrderid(String orderid){
		order_id.set(orderid);
	}
	public String getOrderid(){
		return order_id.get();
	}
	public String getcurrenttimestamp(){
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Date date = new Date();
		timestamp.set(formatter.format(date));
		return timestamp.get();

	}
	public String getBeforetimestamp(){
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DATE, -30);
		System.out.println("Date = " + cal.getTime());
		timestamp.set(formatter.format(cal.getTime()));
		return timestamp.get();


	}
	public String getcurrentdate(){
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date = new Date();
		dateprovided.set(formatter.format(date));
		return dateprovided.get();

	}
	public String getbackdate(){
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DATE, -30);
		System.out.println("Date = " + cal.getTime());
		dateprovided.set(formatter.format(cal.getTime()));
		return dateprovided.get();

	}

	public String RetuninspecifiedFormate(String datetobefomated, String formate) throws ParseException {

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
        Date DateintoDB=formatter.parse(datetobefomated);
		DateFormat dDate=new SimpleDateFormat(formate);
		//formatter.format(datetobefomated.toString());
		return dDate.format(DateintoDB);

	}
	public String returnDate(){

		return dateprovided.get();

	}
	public String returnDatetimestamp(){

		return timestamp.get();

	}
	public void settransaction_id(String trid){
		OrderLatestTransactionID.set(trid);
     }
	public String gettransaction_id(){
		return OrderLatestTransactionID.get();
	}

	public void setAmouttosend(String trid){
		amounttotransfer.set(trid);
	}
	public String getAmouttosend(){
		return amounttotransfer.get();
	}
	public void setAmouttorecieved(String trid){
		amounttoRecieve.set(trid);
	}
	public String getAmouttorecieved(){
		return amounttoRecieve.get();
	}
	public void setTransferFees(String trid){
		transferFees.set(trid);
	}
	public String getTransferFees(){
		return transferFees.get();
	}
	public void setOriginCurrency(String trid){
		OriginCurrency.set(trid);
	}
	public String getOriginCurrency(){
		return OriginCurrency.get();
	}
	public void setRecivedCurrency(String trid){
		recivedCurrency.set(trid);
	}
	public String getRecivedCurrency(){
		return recivedCurrency.get();
	}

	public String VerifyHtmlContent(String data,String tag) throws DocumentException {

	org.jsoup.nodes.Document doc = Jsoup.parse(data);

		String link = doc.select("body").toString().replaceAll("  ","").replaceAll("&lt;","<").replaceAll("&gt;",">").replaceAll("<br>","").replaceAll("<body class=\"test\">","").replaceAll("<.body>","").trim();;

//		String strLineApp = link.text().replaceAll("&"+"nbsp;", " ");
//		strLineApp = strLineApp.replaceAll(String.valueOf((char) 160), " ");
		System.out.println("Value for the tage in response is"+link);
		SAXReader xmlreader=new SAXReader();
		Document doc1=xmlreader.read(new StringReader(link));


		doc1.selectSingleNode(tag).getText();
		System.out.println("Value for the tage in response is"+doc1.selectSingleNode(tag).getText());
		//Assert.assertTrue(doc.selectSingleNode(Node).getText().equals(Expectedvalue),"Expected the Value of <b>"+Node+"</b> Attribute value contains <b>"+Expectedvalue+"</b> but  Actual returned was <b>"+doc.selectSingleNode(Node).getText()+"</b>");


       return doc1.selectSingleNode(tag).getText();

	}
	public static boolean validateXMLSchema(String xsdPath, String xmlPath){
		String updatedpath = System.getProperty("user.dir")+ "/src/test/resources/apiResourceTemplate/";
		try {
			SchemaFactory factory =
					SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
			Schema schema = factory.newSchema(new File(updatedpath+xsdPath));
			Validator validator = schema.newValidator();
			validator.validate(new StreamSource(new File(updatedpath+xmlPath)));
		} catch (IOException | SAXException e) {
			System.out.println("Exception: "+e.getMessage());
			return false;
		}
		return true;
	}
	@Given("^Scan the Page against Accessibility Complainces$")
	public static void Run_AccessibilityTest() throws Throwable{


		//accessibilitySniffer.runCodeSniffer(pr.getdata("Accessibility_Comp"),);
		//Thread.sleep(2000);
		Accessibilityflag=true;
		accessibilityRunner.execute();
		//or you can pass report name
		// accessibilityRunner.execute("Google");
	}
	@Given("^Running the JMeter Performance Scripts$")
	public void performance() throws Throwable
	{
		FileUtils.deleteDirectory(new File(System.getProperty("user.dir")+"/Reports/Performance"));
		Path path = Paths.get(System.getProperty("user.dir")+"/Reports/Performance/");
		Files.createDirectory(path);
		ProcessBuilder processBuilder = new ProcessBuilder();

		processBuilder.command("cmd.exe", "/c", System.getProperty("user.dir")+"/src/main/java/core/Perfomance/bin/Jmeter.bat -n -t "+System.getProperty("user.dir")+"/src/test/resources/PerformanceScripts/saksoft.jmx -l "+System.getProperty("user.dir")+"/src/test/resources/PerformanceScripts/test.jtl & "+System.getProperty("user.dir")+"/src/main/java/core/Perfomance/bin/Jmeter.bat -g "+System.getProperty("user.dir")+"/src/test/resources/PerformanceScripts/test.jtl -o "+System.getProperty("user.dir")+"/Reports/Performance");

		try {
			Process process = processBuilder.start();
			BufferedReader reader =
					new BufferedReader(new InputStreamReader(process.getInputStream()));

			String line;
			while ((line = reader.readLine()) != null) {
				System.out.println(line);
			}
			int exitCode = process.waitFor();
			System.out.println("\nExited with error code : " + exitCode);

		}  catch (IOException e) {
			e.printStackTrace();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Given("^Generate the Detailed Report$")
	public void performanceReportLogger() throws Throwable
	{
		Reporter.addStepLog("<a href='"+System.getProperty("user.dir")+"/Reports/Performance/index.html'>Please See the Detail of Performance by Clicking this link</a>");
	}
	public  void Addlog(String message) throws IOException {
		Reporter.addStepLog(message);
		String sourcePath = "data:image/png;base64,"+((TakesScreenshot)MOBILE_DRIVER_THREAD_LOCAL.get()).
				getScreenshotAs(OutputType.BASE64);;
		Reporter.addScreenCaptureFromPath(sourcePath);
	}

}
