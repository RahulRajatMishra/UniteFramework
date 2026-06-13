package core;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.Socket;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;
//import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.zaproxy.clientapi.core.ApiResponseElement;
import org.zaproxy.clientapi.core.ClientApi;
import org.zaproxy.clientapi.core.ClientApiException;
import org.zaproxy.zap.*;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.MobileCapabilityType;
import io.appium.java_client.windows.WindowsDriver;
import io.restassured.RestAssured;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import org.apache.http.params.CoreConnectionPNames;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.zaproxy.zap.spider.Spider;

public class baseDriver implements apiDriver, webDriver,desktopDriver,mobileDriver
{
	//public static ClientApi ZapScanner;
	public   ThreadLocal<ClientApi> ZapScanner=new ThreadLocal<ClientApi>();


	public static Process p;
	public WebDriver webinit(String browser, String BaseURL, Boolean Grid, Boolean proxyRequired) throws Exception {
		WebDriver dr = null;
		System.out.println("In Web Initiator");
		if(!Grid==true) {
		if(browser.equalsIgnoreCase("chrome"))
		{

			DesiredCapabilities capabilities = DesiredCapabilities.chrome();
			ChromeOptions options = new ChromeOptions();

			if(proxyRequired==true) {


				Proxy proxy = new Proxy();
				proxy.setAutodetect(false);
				proxy.setHttpProxy("localhost:8777");
				proxy.setSslProxy("localhost:8777");
//			static Logger log = Logger.getLogger(ZapLoginTest.class.getName());
				final String ZAP_PROXYHOST = "localhost";
				final int ZAP_PROXYPORT = 8777;
				//final String ZAP_APIKEY = null;

//
				final String[] policyNames = {"directory-browsing", "cross-site-scripting", "sql-injection",
						"path-traversal", "remote-file-inclusion", "server-side-include", "script-active-scan-rules",
						"server-side-code-injection", "external-redirect", "crlf-injection"};
				int currentScanID;
				if(ZapScanner.get()==null){
				ZapScanner.set(new ClientApi(ZAP_PROXYHOST, ZAP_PROXYPORT, null));
				}
				System.out.println("Zap Scanner" + ZapScanner);
				options.setCapability(CapabilityType.PROXY, proxy);
				options.addArguments("--ignore-certificate-errors");
			}
			Map<String, Object> prefs = new HashMap<String, Object>();
			prefs.put("profile.default_content_setting_values.notifications", 2);
			prefs.put("profile.default_content_setting_values.popups", 1);
			prefs.put("download.default_directory", System.getProperty("user.dir")+"\\src\\Data\\Downloads");

			options.setExperimentalOption("prefs", prefs);
			options.addArguments("--start-maximized");
			options.addArguments("disable-infobars");
			options.addArguments("--disable-popup-blocking");
			options.addArguments("--disable-dev-shm-usage");
			options.addArguments("--disable-extensions");
			options.addArguments("--disable-gpu");
			options.addArguments("--no-sandbox");

			options.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);
			options.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);
			options.setBinary("C:/Program Files/Google/Chrome/Application/chrome.exe");
			//options.addArguments("--load-extension=C:/Users/ashwanis/AppData/Local/Google/Chrome/User Data/Default/Extensions/ppkojackhibeogijphhfnamhemklmial/5.0.4.3_0");

			capabilities.setCapability(CapabilityType.PAGE_LOAD_STRATEGY, "none");
			LoggingPreferences logs = new LoggingPreferences(); 
		    logs.enable(LogType.DRIVER, Level.ALL); 
			capabilities.setCapability(CapabilityType.LOGGING_PREFS, logs);

			capabilities.setCapability(ChromeOptions.CAPABILITY, options);
			System.setProperty("webdriver.chrome.driver","./lib/chromedriver.exe");
			dr= new ChromeDriver(capabilities);
			dr.manage().timeouts().implicitlyWait(90, TimeUnit.SECONDS);
			dr.manage().deleteAllCookies();
			dr.get(BaseURL);
		}
		else if (browser.equals("ie"))
		{
			System.out.println("For IE Browser");
		}
		
		else
		{
			DesiredCapabilities capabilities = DesiredCapabilities.firefox();
			FirefoxOptions options = new FirefoxOptions();
			if(proxyRequired==true) {
				//ProcessBuilder processBuilder = new ProcessBuilder();


				//processBuilder.command("cmd.exe","/c","java -jar \"C:\\Program Files\\OWASP\\Zed Attack Proxy\\zap-2.11.1.jar\"");

				Proxy proxy = new Proxy();
				proxy.setAutodetect(false);
				proxy.setHttpProxy("localhost:8777");
				proxy.setSslProxy("localhost:8777");
//			static Logger log = Logger.getLogger(ZapLoginTest.class.getName());
				final String ZAP_PROXYHOST = "localhost";
				final int ZAP_PROXYPORT = 8777;
				//final String ZAP_APIKEY = null;

//
				final String[] policyNames = {"directory-browsing", "cross-site-scripting", "sql-injection",
						"path-traversal", "remote-file-inclusion", "server-side-include", "script-active-scan-rules",
						"server-side-code-injection", "external-redirect", "crlf-injection"};
				int currentScanID;
				if(ZapScanner.get()==null){
				ZapScanner.set(new ClientApi(ZAP_PROXYHOST, ZAP_PROXYPORT, null));
				System.out.println("Zap Scanner" + ZapScanner);
				}
				options.setCapability(CapabilityType.PROXY, proxy);
				options.addArguments("--ignore-certificate-errors");
			}
			Map<String, Object> prefs = new HashMap<String, Object>();
			options.addPreference("profile.default_content_setting_values.notifications", 2);
			options.addPreference("profile.default_content_setting_values.popups", 1);
			options.addPreference("download.default_directory", System.getProperty("user.dir")+"/src/Data/Downloads");
			options.addArguments("--start-maximized");
			options.addArguments("disable-infobars");
			options.addArguments("--disable-popup-blocking");
			options.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);
			options.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);
			capabilities.setCapability(CapabilityType.PAGE_LOAD_STRATEGY, "none");
			LoggingPreferences logs = new LoggingPreferences();
			logs.enable(LogType.DRIVER, Level.ALL);
			capabilities.setCapability(CapabilityType.LOGGING_PREFS, logs);

			capabilities.setCapability(ChromeOptions.CAPABILITY, options);
			System.setProperty("webdriver.gecko.driver","./lib/geckodriver.exe");

			//capabilities.setCapability("marionette", true);
			dr = new FirefoxDriver(capabilities);
			//dr=new marionetteDriver();
			dr.manage().timeouts().implicitlyWait(90,TimeUnit.SECONDS);
			System.out.println("For FF Browser");
			dr.get(BaseURL);
//			DesiredCapabilities capabilities = DesiredCapabilities.chrome();
//			ChromeOptions options = new ChromeOptions();
//			Map<String, Object> prefs = new HashMap<String, Object>();
//			prefs.put("profile.default_content_setting_values.notifications", 2);
//			prefs.put("profile.default_content_setting_values.popups", 1);
//			prefs.put("download.default_directory", System.getProperty("user.dir")+"/src/Data/Downloads");
//
//			options.setExperimentalOption("prefs", prefs);
//			options.addArguments("--start-maximized");
//			options.addArguments("disable-infobars");
//			options.addArguments("--disable-popup-blocking");
//
//
//
////			options.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);
////			options.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);
//			capabilities.setCapability(CapabilityType.PAGE_LOAD_STRATEGY, "none");
//			LoggingPreferences logs = new LoggingPreferences();
//			logs.enable(LogType.DRIVER, Level.ALL);
//			capabilities.setCapability(CapabilityType.LOGGING_PREFS, logs);
//
//			System.setProperty("webdriver.chrome.driver","./lib/chromedriver.exe");
//			dr= new ChromeDriver(capabilities);
//			dr.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
//			dr.manage().deleteAllCookies();
//			dr.get(BaseURL);
		}

		}
		
	  return dr;
	}

	public WebDriver webinit(String browser, String BaseURL, Boolean Grid, Boolean proxyRequired,Boolean headless) throws Exception {
		WebDriver dr = null;
		System.out.println("In Web Initiator");
		if(!Grid==true) {
			if(browser.equalsIgnoreCase("chrome"))
			{
	//			WebDriverManager.chromedriver().setup();
				//System.setProperty("webdriver.chrome.driver", "lib/chromedriver.exe");
				System.setProperty("logback.configurationFile", System.getProperty("user.dir") + "/logback.xml");
				ChromeOptions chromeOptions = new ChromeOptions();
				chromeOptions.setBinary("C:/Program Files/Google/Chrome/Application/chrome.exe");
System.out.println("In Headless Browser mode init methode" );
				chromeOptions.addArguments(Arrays.asList("--log-level=OFF", "--silent", "--headless=true"));
				dr = new ChromeDriver(chromeOptions);
				dr.manage().window().fullscreen();
			}
			else if (browser.equals("ie"))
			{
				System.out.println("For IE Browser");
			}

			else
			{
				DesiredCapabilities capabilities = DesiredCapabilities.firefox();
				FirefoxOptions options = new FirefoxOptions();
				if(proxyRequired==true) {
					Proxy proxy = new Proxy();
					proxy.setAutodetect(false);
					proxy.setHttpProxy("localhost:8777");
					proxy.setSslProxy("localhost:8777");
//			static Logger log = Logger.getLogger(ZapLoginTest.class.getName());
					final String ZAP_PROXYHOST = "localhost";
					final int ZAP_PROXYPORT = 8777;
					//final String ZAP_APIKEY = null;

//
					final String[] policyNames = {"directory-browsing", "cross-site-scripting", "sql-injection",
							"path-traversal", "remote-file-inclusion", "server-side-include", "script-active-scan-rules",
							"server-side-code-injection", "external-redirect", "crlf-injection"};
					int currentScanID;
					if(ZapScanner.get()==null) {
						ZapScanner.set(new ClientApi(ZAP_PROXYHOST, ZAP_PROXYPORT, null));
						System.out.println("Zap Scanner" + ZapScanner);
					}
					options.setCapability(CapabilityType.PROXY, proxy);
					options.addArguments("--ignore-certificate-errors");
				}
				Map<String, Object> prefs = new HashMap<String, Object>();
				options.addPreference("profile.default_content_setting_values.notifications", 2);
				options.addPreference("profile.default_content_setting_values.popups", 1);
				options.addPreference("download.default_directory", System.getProperty("user.dir")+"/src/Data/Downloads");
				options.addArguments("--start-maximized");
				options.addArguments("disable-infobars");
				options.addArguments("--disable-popup-blocking");
				options.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);
				options.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);
				capabilities.setCapability(CapabilityType.PAGE_LOAD_STRATEGY, "none");
				LoggingPreferences logs = new LoggingPreferences();
				logs.enable(LogType.DRIVER, Level.ALL);
				capabilities.setCapability(CapabilityType.LOGGING_PREFS, logs);

				capabilities.setCapability(ChromeOptions.CAPABILITY, options);
				System.setProperty("webdriver.gecko.driver","./lib/geckodriver.exe");

				//capabilities.setCapability("marionette", true);
				dr = new FirefoxDriver(capabilities);
				dr.manage().timeouts().implicitlyWait(90,TimeUnit.SECONDS);
				//dr=new marionetteDriver();
				System.out.println("For FF Browser");
				dr.get(BaseURL);
//			DesiredCapabilities capabilities = DesiredCapabilities.chrome();
//			ChromeOptions options = new ChromeOptions();
//			Map<String, Object> prefs = new HashMap<String, Object>();
//			prefs.put("profile.default_content_setting_values.notifications", 2);
//			prefs.put("profile.default_content_setting_values.popups", 1);
//			prefs.put("download.default_directory", System.getProperty("user.dir")+"/src/Data/Downloads");
//
//			options.setExperimentalOption("prefs", prefs);
//			options.addArguments("--start-maximized");
//			options.addArguments("disable-infobars");
//			options.addArguments("--disable-popup-blocking");
//
//
//
////			options.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);
////			options.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);
//			capabilities.setCapability(CapabilityType.PAGE_LOAD_STRATEGY, "none");
//			LoggingPreferences logs = new LoggingPreferences();
//			logs.enable(LogType.DRIVER, Level.ALL);
//			capabilities.setCapability(CapabilityType.LOGGING_PREFS, logs);
//
//			System.setProperty("webdriver.chrome.driver","./lib/chromedriver.exe");
//			dr= new ChromeDriver(capabilities);
//			dr.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
//			dr.manage().deleteAllCookies();
//			dr.get(BaseURL);
			}

		}

		return dr;
	}

	public WindowsDriver desktopinit(String Application) throws Exception {
//		String command="C:/Program Files (x86)/Windows Application Driver/WinAppDriver.exe";
//
//		ProcessBuilder processBuilder = new ProcessBuilder(command).inheritIO();
//		p=processBuilder.start();

		WindowsDriver desktopSession = null;
		DesiredCapabilities capabilities = new DesiredCapabilities();
		capabilities.setCapability("app", Application);
		capabilities.setCapability("platformName","Windows");
		capabilities.setCapability("deviceName", "WindowsPC");
		capabilities.setCapability("ms:waitForAppLaunch", "8");
		capabilities.setCapability("ms:experimental-webdriver", false);
//		AppiumOptions options = new AppiumOptions();
//		options.AddAdditionalCapability("app", AppPath);
//		options.AddAdditionalCapability("ms:waitForAppLaunch", $"{SecondsToWaitOnOpen}");
//		options.AddAdditionalCapability("ms:experimental-webdriver", false);
		desktopSession = new WindowsDriver(new URL("http://127.0.0.1:4723"), capabilities);
		Thread.sleep(10000);
		desktopSession.manage().timeouts().implicitlyWait(90, TimeUnit.SECONDS);

		return desktopSession;
	}

	public AppiumDriver mobileinit(String Device, String appPackage,String AppActivity,String Platform,String Application) throws Exception {
//		String command="C:/Program Files (x86)/Windows Application Driver/WinAppDriver.exe";
//
//		ProcessBuilder processBuilder = new ProcessBuilder(command).inheritIO();
//		p=processBuilder.start();
//		DesiredCapabilities Appiumcap = null;
//		AppiumDriverLocalService service;
//		AppiumServiceBuilder builder;
//		Appiumcap = new DesiredCapabilities();
//		Appiumcap.setCapability("noReset", "false");
//
//		//Build the Appium service
//		builder = new AppiumServiceBuilder();
//		builder.withIPAddress("127.0.0.1");
//		builder.usingPort(4783);
//		builder.withCapabilities(Appiumcap);
//		builder.withArgument(GeneralServerFlag.SESSION_OVERRIDE);
//		builder.withArgument(GeneralServerFlag.LOG_LEVEL,"error");
//
//		//Start the server with the builder
//		service = AppiumDriverLocalService.buildService(builder);
//		service.start();
		AppiumDriver mobileDriver;

		DesiredCapabilities cap = new DesiredCapabilities();

		cap.setCapability(MobileCapabilityType.PLATFORM_NAME,Platform);
		cap.setCapability(MobileCapabilityType.DEVICE_NAME, Device);
		cap.setCapability(MobileCapabilityType.NEW_COMMAND_TIMEOUT, "600000");
		cap.setCapability(MobileCapabilityType.AUTOMATION_NAME, "UiAutomator2");
		cap.setCapability(MobileCapabilityType.PLATFORM_VERSION, "13");
		cap.setCapability(MobileCapabilityType.NO_RESET, "false");
		cap.setCapability("appWaitActivity", AppActivity);
		if(!Application.equalsIgnoreCase("")) {
			cap.setCapability(MobileCapabilityType.APP, Application);
		}
		else
		{
			cap.setCapability("appPackage", appPackage);
			cap.setCapability("appActivity", AppActivity);
		}
		mobileDriver = new AndroidDriver<MobileElement>(new URL("http://127.0.0.1:4783/wd/hub"),cap);
		mobileDriver.manage().timeouts().implicitlyWait(90,TimeUnit.SECONDS);
		return mobileDriver;
	}
	public RequestSpecification apiinit(String baseurl) {
		// TODO Auto-generated method stub
		RequestSpecification httpRequest;
//		System.out.println("In API Initiator");
		RestAssured.baseURI = baseurl;
		@SuppressWarnings("deprecation")
		RestAssuredConfig config = RestAssured.config()
		        .httpClient(HttpClientConfig.httpClientConfig()
		                .setParam(CoreConnectionPNames.CONNECTION_TIMEOUT, 100000)
		                .setParam(CoreConnectionPNames.SO_TIMEOUT, 100000));
		//System.out.println(RestAssured.baseURI);
		httpRequest = RestAssured.given().config(config);
		return httpRequest;
	}

	public ClientApi ReturnZapScanner() {
		System.out.println("Zap Scanner Return method"+ZapScanner.get());
		return ZapScanner.get();
	}

	public Process ReturncurrentProcess() {
		System.out.println("Zap Scanner Return method"+ZapScanner);
		return p;
	}



}