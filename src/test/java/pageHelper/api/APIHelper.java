package pageHelper.api;

import Reporter.ExtentTestManager;
import cucumber.Reporter;
import com.relevantcodes.extentreports.LogStatus;
import core.apiHelper;
import core.baseDriverHelper;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.log4j.Logger;
import org.dom4j.DocumentException;
import org.xml.sax.SAXException;
import pageHelper.bddDriver;
import utils.DriverController;
import utils.Log;

import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;


public class APIHelper {
	String URI;

//	String EmployeeID;
	public apiHelper apiDriver;
	private bddDriver DriverInstance;



	public APIHelper(bddDriver contextSteps) throws Exception {
		this.DriverInstance = contextSteps;

		System.out.println(this.DriverInstance);
		apiDriver=new baseDriverHelper(DriverInstance.getApiDriver(),DriverInstance.API_RESPONCE_THREAD_LOCAL.get());

	}
	public APIHelper(RequestSpecification dr, Response respoence) throws Exception {
		//this.DriverInstance = contextSteps;

		//System.out.println(this.DriverInstance);
		apiDriver=new baseDriverHelper(dr,respoence);
	}
	
	
	
	@Given("^I have submit a SPQR request for \"([^\"]*)\"$") 
	public void SubmitSPQRRequest(String s) throws Exception {
		URI="https://7e8cac1f-5d7b-48e7-82f1-3d2aec9a1e56.mock.pstmn.io";
		URI = URI.concat("/api/v1");

		apiDriver.setContentType("application/json");
		apiDriver.updateAttributeInRequestBody("SPQR_Input_Request.json","//header//dataContractName",s);
		//apiDriver.updateAttributeInRequestBody("SPQR_Input_Request.json","//ORDER/TARGET_DETAILS/TARGET_IDENTIFIER/Telephone",s2);
		//Log.report(apiDriver.ReturnPaylod());
		//Reporter.addStepLog("<textarea readonly>"+apiDriver.ReturnPaylod()+"</textarea>");
		apiDriver.generatePayLoad();
		apiDriver.submitRequest(Method.POST,URI);
		//Log.report("Response Body After Request: ");
		//Reporter.addStepLog("Response Body After Request: ");
		//Log.report(apiDriver.RetrurnResponce());
		Reporter.addStepLog("<textarea readonly>"+ apiDriver.RetrurnResponce()+"</textarea>");
		apiDriver.assertStatusCode(apiDriver.RESPONSE_CODE_200);
		//apiDriver.assertStringInResponceBody(s);

		//Log.report("Testing");
		
	}
	
	
	@Then("^Responce should contains the Servey Required as \"([^\"]*)\"$")
	public void VerifyEmployeeDetailCreated(String s) throws IOException, SAXException, ParserConfigurationException, DocumentException {
		
		apiDriver.assertResponceBodyAttribute("header.dataContractName", s);
		//Reporter.addStepLog("The Value of node :<b>header.dataContractName</b> is "+ s);
		//Log.report("The Value of node :<b>header.dataContractName</b> is "+ s);
	}

	@Given("^I have submit a SPQR request for \"([^\"]*)\" test$")
	public void SubmitSPQRRequesttest(String s) throws Exception {
		System.out.println("test1");
	}


	@Then("^Responce should contains the Servey Required as \"([^\"]*)\" test$")
	public void VerifyEmployeeDetailCreatedtest(String s) throws IOException, SAXException, ParserConfigurationException, DocumentException {

		System.out.println();
	}



}

