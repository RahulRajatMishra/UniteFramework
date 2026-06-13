package bddRunner;


import com.cucumber.listener.Reporter;
import cucumber.api.CucumberOptions;
import cucumber.api.testng.AbstractTestNGCucumberTests;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import utils.MockServer;
import utils.PropertyReader;
import utils.maiUtility;

import java.io.File;
import java.io.IOException;

@CucumberOptions(

		features = {"src/test/resources/FeatureFile/Demo2.feature"}, glue = {"pageHelper"},
		plugin = {"com.cucumber.listener.ExtentCucumberFormatter:target/cucumber-reports/SIT/report.html"},
		tags = {"@chrome", "~@exclude"},

		dryRun = false
)

public class DemoRunnerWeb extends AbstractTestNGCucumberTests  {
	public static String message;
	MockServer mock=new MockServer();



	@BeforeSuite
	public void initializeMock() throws IOException {
//		MockServer.MockServerSetup();
	}
	
	@AfterClass
	 public static void writeExtentReport() throws IOException {
	 PropertyReader prpertyreader = new PropertyReader();
	 Reporter.loadXMLConfig(new File(System.getProperty("user.dir") +"/"+prpertyreader.readproperty("reportConfigPath")));
	 Reporter.setSystemInfo("User Name", System.getProperty("user.name"));
     Reporter.setSystemInfo("Time Zone", System.getProperty("user.timezone"));
     Reporter.setSystemInfo("Machine", "Windows 10" + "64 Bit");
     Reporter.setSystemInfo("Selenium", "3.7.0");
     Reporter.setSystemInfo("Maven", "3.5.2");
     Reporter.setSystemInfo("Java Version", "1.8.0_151");
      //Sent the Email
     System.out.println(prpertyreader.readproperty("to"));
//     maiUtility ml=new maiUtility();
//     message="<p>Hi All,</p><p>A Test Execution build was triggered and the execution has been completed.</p><p>For the detailed Information’s, please refer the attached html report.</p><p>Thanks,<br/>QA Team</p>";
//		ml.SendEmail(message,"target//cucumber-reports//SIT//report.html");

	}
	@AfterSuite
	public void TearDown() throws IOException {
		//mock.MockServerTearDown();
//		maiUtility ml=new maiUtility();
//		message="<p>Hi All,</p><p>A Test Execution build was triggered and the execution has been completed.</p><p>For the detailed Information’s, please refer the attached html report.</p><p>Thanks,<br/>QA Team</p>";
//		ml.SendEmail(message,"target//cucumber-reports//SIT//report.html");

	}

}