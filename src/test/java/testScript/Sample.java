package testScript;

import org.testng.Assert;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import utils.DataReader;
import utils.TestInfo;
import utils.driver;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Sample extends driver {


	@Test(groups = { "api" })
	public void Employee_API_test() throws Exception
	{

		API.get().SubmitSPQRRequest("WAG");
		API.get().VerifyEmployeeDetailCreated("WAG");

	}
	@Test(groups = { "api" })
	public void Employee_API_test2() throws Exception
	{

		API.get().SubmitSPQRRequest("WAG");
		API.get().VerifyEmployeeDetailCreated("WAG1");

	}
	@Parameters({"Browser","Proxy"})
	@TestInfo(testCaseId="TC-002", testCaseDescription ="Search Functionality on Browser", US_ID="US-23", US_Des="As a user, I can search a keyword and Page should be secure")
	@Test(groups = { "web" })
	public void Search_Functionality_WithSecurity(String Browser,@Optional("false") boolean proxy) throws Throwable
	{
		HomePage.get().EnterSerchKey("Selenium");
		PerformSecuityScan();
		HomePage.get().Click_on_Suggestion("selenium");
		HomePage.get().VerifySearchresult("Selenium");
		PerformSecuityScan();

	}
	@Parameters({"Browser","Proxy"})
	@TestInfo(testCaseId="TC-002", testCaseDescription ="Search Functionality on Browser", US_ID="US-23", US_Des="As a user, I can search a keyword and Page should be Accessibility Compliant")
	@Test(groups = { "web" })
	public void Search_Functionality_withAccessibility(String Browser,@Optional("false") boolean proxy) throws Throwable
	{
		HomePage.get().EnterSerchKey("Selenium");
		Run_AccessibilityTest();
		HomePage.get().Click_on_Suggestion("selenium");
		HomePage.get().VerifySearchresult("Selenium");
		Run_AccessibilityTest();
		Assert.fail("Failed Intentionally");
	}

	@Parameters({"Browser","Proxy"})
	@Test(groups = { "web" })
	public void Search_Functionality(String Browser,@Optional("false") boolean proxy) throws Throwable
	{
		HomePage.get().EnterSerchKey("Selenium");


	}

	@Parameters({"App"})
	@Test(groups = { "desktop" })
	public void Calculator(String app) throws Exception
	{
		Calculator.get().ClickonaNumber("One");
		Calculator.get().ClikonanOperator("Plus");
		Calculator.get().ClickonaNumber("Seven");
		Calculator.get().ClikonanOperator("Equals");
		Calculator.get().VerifyResult("8");
		Assert.fail("Failed Intentionally");

	}
	@Parameters({"Mapp","appActivity","appPackage","device"})
	@Test(groups = { "mobile" })
	public void Wiki(String Mapp,String appActivity,String appPackage,String device) throws Exception
	{
		WikiMobile.get().ClickOnSearch();
		WikiMobile.get().EnterSerchKey("Wiki");
		WikiMobile.get().VerifySearchresult("Wiki");
		Assert.fail("Failed Intentionally");

	}

	@Test(groups = { "performance" })
	public void performance() throws Exception
	{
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


		//System.out.println("Command is"+"cmd.exe"+",/c,"+System.getProperty("user.dir")+"/src/main/java/core/Perfomance/bin/Jmeter -n -t "+System.getProperty("user.dir")+"/src/test/resources/PerformanceScripts/saksoft.jmx -l "+System.getProperty("user.dir")+"/src/test/resources/PerformanceScripts/test.jtl & "+System.getProperty("user.dir")+"/src/main/java/core/Perfomance/bin/Jmeter -g "+System.getProperty("user.dir")+"/src/test/resources/PerformanceScripts/test.jtl -o "+System.getProperty("user.dir")+"/Reports//perform");

	}

}


