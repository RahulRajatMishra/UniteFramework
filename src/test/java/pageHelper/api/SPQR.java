package pageHelper.api;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Map;
import Reporter.ExtentTestManager;
import javax.xml.parsers.ParserConfigurationException;

import com.relevantcodes.extentreports.LogStatus;
import org.dom4j.DocumentException;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.xml.sax.SAXException;

import core.apiHelper;
import core.baseDriverHelper;
import cucumber.api.DataTable;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.RestAssured;
import io.restassured.http.Headers;
import io.restassured.http.Method;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import pageHelper.bddDriver;
import com.cucumber.listener.Reporter;


public class SPQR{
	String URI;
	
//	String EmployeeID;
	public apiHelper apiDriver;
	private bddDriver DriverInstance;
	

	public SPQR(bddDriver contextSteps) throws Exception {
		this.DriverInstance = contextSteps;
		
		System.out.println(this.DriverInstance);
		apiDriver=new baseDriverHelper(DriverInstance.getApiDriver(),DriverInstance.API_RESPONCE_THREAD_LOCAL.get());
	}
	public SPQR(RequestSpecification dr,Response respoence) throws Exception {
		//this.DriverInstance = contextSteps;

		//System.out.println(this.DriverInstance);
		apiDriver=new baseDriverHelper(dr,respoence);
	}
	
	
	

	public void SubmitSPQRRequest(String s) throws Exception {
		URI="https://7e8cac1f-5d7b-48e7-82f1-3d2aec9a1e56.mock.pstmn.io";
		URI = URI.concat("/api/v1");

		apiDriver.setContentType("application/json");
		apiDriver.updateAttributeInRequestBody("SPQR_Input_Request.json","//header//dataContractName",s);
		//apiDriver.updateAttributeInRequestBody("SPQR_Input_Request.json","//ORDER/TARGET_DETAILS/TARGET_IDENTIFIER/Telephone",s2);
		ExtentTestManager.getTest().log(LogStatus.INFO, "<textarea readonly> PayLoad is :-"+apiDriver.ReturnPaylod()+"</textarea>");

		apiDriver.generatePayLoad();


		apiDriver.submitRequest(Method.POST,URI);
		ExtentTestManager.getTest().log(LogStatus.INFO, "Response Body After Request: <textarea readonly>"+ apiDriver.RetrurnResponce()+"</textarea>");

		apiDriver.assertStatusCode(apiDriver.RESPONSE_CODE_200);
		//apiDriver.assertStringInResponceBody(s);
		
	}
	
	

	public void VerifyEmployeeDetailCreated(String s) throws IOException, SAXException, ParserConfigurationException, DocumentException {
		
		apiDriver.assertResponceBodyAttribute("header.dataContractName", s);
		ExtentTestManager.getTest().log(LogStatus.INFO, "The Value of node :<b>header.dataContractName</b> is "+ s);

	}
	
	
	
	}

