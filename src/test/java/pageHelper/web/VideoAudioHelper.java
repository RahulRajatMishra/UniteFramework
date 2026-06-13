package pageHelper.web;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

import core.desktopHelper;
import core.mobileHelper;
import gherkin.lexer.Vi;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.openqa.selenium.*;

import com.relevantcodes.extentreports.LogStatus;

import Reporter.ExtentTestManager;
import core.baseDriverHelper;
import core.webHelper;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.python.antlr.ast.For;
import org.sikuli.hotkey.Keys;
import org.sikuli.script.Finder;
import org.sikuli.script.Match;
import org.sikuli.script.Pattern;
import org.testng.Assert;
import org.testng.Reporter;
import pageHelper.bddDriver;
import ru.yandex.qatools.ashot.comparison.ImageDiff;
import ru.yandex.qatools.ashot.comparison.ImageDiffer;
import utils.AudioUtils;
import utils.driver;

import javax.imageio.ImageIO;

import static core.baseDriverHelper.VideoName;

public class VideoAudioHelper {

	public  webHelper webDriver;
	String path = System.getProperty("user.dir");
	WebDriver webdriver;
	final AudioUtils recorder;
	final long RECORD_TIME = 10000;
	int VIDEO_SCREENSHOT_FRAME = 7;
	public static BufferedImage img1 = null;
	public static BufferedImage img2 = null;
	public static String previousimagename = null;
	public static String previousimagebase64 = null;
	public static BufferedImage FirstImage=null;
	public static BufferedImage SecondImage=null;
	public static Pattern pa1=null;
	public static Finder f1=null;
	public mobileHelper mobileDriver;
	public desktopHelper desktopDriver;

	public VideoAudioHelper(WebDriver driver)
	{
		webDriver=new baseDriverHelper(driver);
		webdriver = driver;
		recorder = new AudioUtils();
	}

	public void openYouTubeVideo(String url)
	{
		webdriver.get(url); //Sample Video
		ExtentTestManager.getTest().log(LogStatus.PASS, " Step: Video is opened");
	}
	
	public void getScreenshotFromVideo() throws Exception
	{
		Thread.sleep(1000);
		if(webdriver.findElements(By.xpath("//button[@title='Full screen (f)']")).size()>0)
		{
			webDriver.Clickon(webDriver.getwebelement("//button[@title='Full screen (f)']"));
			for(int i =1;i<50;i++)
			{
				try {
					webDriver.getwebelement("//button[@title='Exit full screen (f)']").isDisplayed();
					break;
				} catch (Exception e) {
					// TODO: handle exception
					Thread.sleep(10);
				}
			}
		}
		
		Thread.sleep(2000);
		int time =1;
		while(time!=(VIDEO_SCREENSHOT_FRAME+1))
		{	
			recorder.getScreenshotDriver(path+"\\src\\test\\resources\\VideoAudio\\Screenshot\\"+"Act_"+time+".jpg",webdriver);
			Thread.sleep(4000);
			time++;
		}

	//	ExtentTestManager.getTest().log(LogStatus.PASS, " Step: Screenshot is taken");

	}
	
	public void getScreenshotAndAudioFromVideo() throws Exception
	{
        // creates a new thread that waits for a specified
        // of time before stopping
        Thread stopper = new Thread(new Runnable() {
            public void run() {
                try {
                	try {
						getScreenshotFromVideo();
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
                    Thread.sleep(RECORD_TIME);
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
                recorder.finish();
                try {
					webDriver.getwebelement("//button[@title='Exit full screen (f)']").click();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
                //webdriver.quit();
            }
        });
        stopper.start();
 
        // start recording
        recorder.start(new File(path+"\\src\\test\\resources\\VideoAudio\\Audio\\RecordAudio.wav"));
        
        recorder.finish();
	}
	
	public boolean verifyAudioWorkingFine() throws Exception
	{
		String actualSubtitle = recorder.convertSpeectToText(path+"\\src\\test\\resources\\VideoAudio\\Audio\\RecordAudio.wav");
		String expectedSubtitle = recorder.readFileAsString(path+"\\src\\test\\resources\\VideoAudio\\Audio\\SUBTITLE.txt");
		actualSubtitle = actualSubtitle.trim();
		try {
			actualSubtitle = actualSubtitle.substring(25);
		} catch (Exception e) {
			// TODO: handle exception
		}
		ExtentTestManager.getTest().log(LogStatus.INFO, " Actual Subtitle:"+ actualSubtitle);
		ExtentTestManager.getTest().log(LogStatus.INFO, " Expected Subtitle:"+ expectedSubtitle);
		int matchCount =0;
		Object[] ex = expectedSubtitle.split("\\s");
		try {
			Object[] ac = actualSubtitle.split("\\s");
			System.out.println(ex.length);
			Arrays.sort(ex);
			Arrays.sort(ac);
				for(int j=0;j<ac.length;j++)
				{
					if(Arrays.binarySearch(ex, ac[j])>=0)
					{
						matchCount++;	
					}
				}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		System.out.println(matchCount);
		if(matchCount>=28)
		{
			ExtentTestManager.getTest().log(LogStatus.PASS, "Subtitle of the Audio is Matching by "+((matchCount*100/ex.length))+" %");
			return true;
		}
		ExtentTestManager.getTest().log(LogStatus.FAIL, "Subtitle of the Audio is Not Matching by "+((matchCount*100/ex.length))+" %" );
		return false;
	}
	
	public boolean verifyVideoWorkingFine() throws Exception
	{
		boolean falg = false;
		for(int i=2;i<=VIDEO_SCREENSHOT_FRAME;i++)
		{
			double dV = 0d;
			try {
				BigDecimal d = recorder.compare(i-1, i, path+"\\src\\test\\resources\\VideoAudio\\Screenshot\\");
				dV = d.doubleValue();
			} catch (Exception e) {
				// TODO: handle exception
			}
			System.out.println(dV);
//			ExtentTestManager.getTest().log(LogStatus.INFO, " Score of Screenshot of :"+(i-1)+" is "+dV);
			if(dV<98.00)
			{
				falg = true;
				
			}
		}
		if(falg)
		{
			ExtentTestManager.getTest().log(LogStatus.PASS, "Video is Streaming Correctly" );
		}else
		{
			ExtentTestManager.getTest().log(LogStatus.FAIL, "Video is Not Streaming Correctly" );
		}
		
		return falg;
	}
	
	public boolean verifyAudioByFingerPrint()
	{
		boolean flag = recorder.getFingerPrintBySound(path+"\\src\\test\\resources\\VideoAudio\\Audio\\RecordAudio.wav", path+"\\src\\test\\resources\\VideoAudio\\Audio\\Exp_RecordAudio.wav"); 
		if(flag)
		{
			ExtentTestManager.getTest().log(LogStatus.PASS, "Audio is Matched by FingerPrint" );
		}else
		{
			ExtentTestManager.getTest().log(LogStatus.FAIL, "Audio is Not Matched by FingerPrint");
		}
		
		return flag;
	}

	public void loginintoNetflix() throws Exception {
		webDriver.Clickon(webDriver.getwebelement("//a[text()='Sign In']"));
		webDriver.SendKeys(webDriver.getwebelement("//input[@name='userLoginId']"),"ashwani.hcst@gmail.com");
		webDriver.SendKeys(webDriver.getwebelement("//input[@name='password']"),"ashwani@nfs");
		webDriver.Clickon(webDriver.getwebelement("//button[text()='Sign In']"));
		webDriver.Clickon(webDriver.getwebelement("//a[@class='profile-link']/div/div"));


	}

	public void PlayVideo() throws Exception {
		VideoName=webDriver.Getattribute(webDriver.getwebelement("//*[@class='titleWrapper']//img"),"title");

		webDriver.Clickon(webDriver.getwebelement("//a[@data-uia='play-button']"));
		webDriver.getwebelement("//div[@class='ltr-1dcjcj4 ssBtnNetflix']");
		for(int i=0;i<5;i++) {
			// Hower and Click


			hoverVideoPlayer();
			webDriver.Clickon(webDriver.getwebelement("//div[@class='ltr-1dcjcj4 ssBtnNetflix']"));

			hoverVideoPlayer();
			compairImage();
			// Get Time

		}

	}
	public void hovertoVideoPlayer() throws InterruptedException {
		//By videoElement = By.xpath("//video");
		By videoElement = By.cssSelector(".html5-main-video");
		webDriver.Moveon(webDriver.getwebelement("//*[@class='playerDiv']"));
		//new Actions(webdriver).moveToElement(webdriver.findElement(videoElement)).perform();
		new Actions(webdriver).sendKeys(Keys.SPACE).build().perform();

		//new Actions(webdriver).moveToElement(webdriver.findElement(videoElement)).perform();

	}
	public void hoverVideoPlayer() {
		//By videoElement = By.xpath("//video");
//		By videoElement = By.cssSelector(".html5-main-video");
		//new Actions(webdriver).moveToElement(webdriver.findElement(videoElement)).perform();
		new Actions(webdriver).sendKeys(Keys.SPACE).build().perform();

		//new Actions(webdriver).moveToElement(webdriver.findElement(videoElement)).perform();

	}
	public void compairImage() throws IOException, InterruptedException {
		Thread.sleep(40000);
		String Dir=System.getProperty("user.dir")+"\\src\\Data\\Downloads";
		File file = new File(Dir);


		// returns an array of all files
		String[] fileList = file.list();
		String Screenshotfile = null;

		for(String str : fileList) {
			if(str.startsWith("Screenshotter--"))
			{
				Screenshotfile=str;

				break;
			}
			else
			{
				System.out.println("Need to Find the Screenshot");
			}
		}
		if(img1==null)
		{
			String base64 = null;
			img1 = ImageIO.read(new File(Dir+"//"+Screenshotfile));
			FirstImage = ImageIO.read(new File(Dir+"//"+Screenshotfile));

			int w1 = img1.getWidth();

			int h1 = img1.getHeight();
			System.out.println("Width Img1-"+w1);
			System.out.println("Hight Img1-"+h1);
			try{
				InputStream iSteamReader = new FileInputStream(Dir+"//"+Screenshotfile);
				byte[] imageBytes = IOUtils.toByteArray(iSteamReader);
				base64 = Base64.getEncoder().encodeToString(imageBytes);
				System.out.println(base64);
				iSteamReader.close();
			}catch(Exception e){
				e.printStackTrace();
			}
			base64= "data:image/png;base64,"+base64;
			File fileprocessed = new File(Dir+"//"+Screenshotfile);
			if(fileprocessed.delete())
			{
				System.out.println("File deleted successfully");
			}
			else
			{
				System.out.println("Failed to delete the file");
			}
			ExtentTestManager.getTest().log(LogStatus.INFO, "This is the First Captured Frame"+
					ExtentTestManager.getTest().addBase64ScreenShot(base64));
			previousimagename=Screenshotfile;
			previousimagebase64=base64;

		}
		else {
		String base64 = null;
			img2 = ImageIO.read(new File(Dir+"//"+Screenshotfile));
			SecondImage=ImageIO.read(new File(Dir+"//"+Screenshotfile));
			File fileprocessed = new File(Dir+"//"+Screenshotfile);
			try{
				InputStream iSteamReader = new FileInputStream(Dir+"//"+Screenshotfile);
				byte[] imageBytes = IOUtils.toByteArray(iSteamReader);
				base64 = Base64.getEncoder().encodeToString(imageBytes);
				System.out.println(base64);
				iSteamReader.close();
			}catch(Exception e){
				e.printStackTrace();
			}
			base64= "data:image/png;base64,"+base64;
			if(fileprocessed.delete())
			{
				System.out.println("File deleted successfully");
			}
			else
			{
				System.out.println("Failed to delete the file");
			}
			int w1 = img1.getWidth();
			int w2 = img2.getWidth();
			int h1 = img1.getHeight();
			int h2 = img2.getHeight();

			System.out.println("Width-"+w1+":"+w2);
			System.out.println("Hight-"+h1+":"+h2);
int w=0;
int h=0;
		if(w1>w2)
		{
			w=w2;
		}
		else
		{
			w=w1;
		}
			if(h1>h2)
			{
				h=h2;
			}
			else
			{
				h=h1;
			}
				long diff = 0;
				for (int j = 0; j < h; j++) {
					for (int i = 0; i < w; i++) {
						//Getting the RGB values of a pixel
						int pixel1 = img1.getRGB(i, j);
						Color color1 = new Color(pixel1, true);
						int r1 = color1.getRed();
						int g1 = color1.getGreen();
						int b1 = color1.getBlue();
						int pixel2 = img2.getRGB(i, j);
						Color color2 = new Color(pixel2, true);
						int r2 = color2.getRed();
						int g2 = color2.getGreen();
						int b2 = color2.getBlue();
						//sum of differences of RGB values of the two images
						long data = Math.abs(r1 - r2) + Math.abs(g1 - g2) + Math.abs(b1 - b2);
						diff = diff + data;
					}
				}
				double avg = diff / (w1 * h1 * 3);
				double percentage = (avg / 255) * 100;
				System.out.println("Difference: " + percentage);
				img1=img2;

				ExtentTestManager.getTest().log(LogStatus.INFO, "Comparision Between-"+ previousimagename+" and "+Screenshotfile+
						ExtentTestManager.getTest().addBase64ScreenShot(previousimagebase64)
				+ExtentTestManager.getTest().addBase64ScreenShot(base64)
				);
			previousimagename=Screenshotfile;
			previousimagebase64=base64;

			//Assert.assertEquals(percentage>2, true,"Two Frames is having difference more than 5%");
			//BufferedImage FirstImage = ImageIO.read(new File(System.getProperty("user.dir") +"\\Images\\googleLogo.png"));
			ImageDiffer imgDiff = new ImageDiffer();
			ImageDiff differance = imgDiff.makeDiff(SecondImage, FirstImage);
			Assert.assertTrue(differance.hasDiff(),"Result of Image comparsion");
		}

	}

	public void compare() throws IOException, InterruptedException {
//		Screen screen=new Screen();
//		Pattern pa1=new Pattern(path+"Exp_"+exp+".jpg");
		BigDecimal score = null;
		Thread.sleep(5000);
		String Dir=System.getProperty("user.dir")+"\\src\\Data\\Downloads";
		File file = new File(Dir);


		// returns an array of all files
		String[] fileList = file.list();
		String Screenshotfile = null;
		for(String str : fileList) {
			if(str.startsWith("Screenshotter--"))
			{
				Screenshotfile=str;

				break;
			}
			else
			{
				System.out.println("Need to Find the Screenshot");
			}
		}
		if(pa1==null) {
			pa1 = new Pattern(Dir + "//" + Screenshotfile);
			String base64=null;
			try{
				InputStream iSteamReader = new FileInputStream(Dir+"//"+Screenshotfile);
				byte[] imageBytes = IOUtils.toByteArray(iSteamReader);
				base64 = Base64.getEncoder().encodeToString(imageBytes);
				System.out.println(base64);
				iSteamReader.close();
			}catch(Exception e){
				e.printStackTrace();
			}
			base64= "data:image/png;base64,"+base64;
			File fileprocessed = new File(Dir+"//"+Screenshotfile);
			if(fileprocessed.delete())
			{
				System.out.println("File deleted successfully");
			}
			else
			{
				System.out.println("Failed to delete the file");
			}
			ExtentTestManager.getTest().log(LogStatus.INFO, "This is the First Captured Frame"+
					ExtentTestManager.getTest().addBase64ScreenShot(base64));
			previousimagename=Screenshotfile;
			previousimagebase64=base64;
		}
		else
		{
			f1=new Finder(Dir + "//" + Screenshotfile);
			try {
				f1.find(pa1);
				if(f1.hasNext()){

					Match m=f1.next();
					score = BigDecimal.valueOf((m.getScore()*100)).setScale(2, RoundingMode.HALF_UP);
					//System.out.println("Match found with "+exp+" image "+(m.getScore()*100)+"%");
					f1.destroy();
					String base64=null;
					try{
						InputStream iSteamReader = new FileInputStream(Dir+"//"+Screenshotfile);
						byte[] imageBytes = IOUtils.toByteArray(iSteamReader);
						base64 = Base64.getEncoder().encodeToString(imageBytes);
						System.out.println(base64);
						iSteamReader.close();
					}catch(Exception e){
						e.printStackTrace();
					}
					base64= "data:image/png;base64,"+base64;

					ExtentTestManager.getTest().log(LogStatus.INFO, "This is the First Captured Frame"+
							ExtentTestManager.getTest().addBase64ScreenShot(base64));
					previousimagename=Screenshotfile;
					previousimagebase64=base64;
					pa1 = new Pattern(Dir + "//" + Screenshotfile);
					File fileprocessed = new File(Dir+"//"+Screenshotfile);
					if(fileprocessed.delete())
					{
						System.out.println("File deleted successfully");
					}
					else
					{
						System.out.println("Failed to delete the file");
					}

				}
				else{

					System.out.println("No Match Found");
				}

			} catch (Exception e) {
				// TODO: handle exception
			}
			//return score;
		}
		ExtentTestManager.getTest().log(LogStatus.INFO,"Comparisin Score is"+score);
		//Finder f1=new Finder(screen.capture().getImage());


	}
	public  String  Get_video_play_time() throws Exception {

		webdriver.get("https://www.zee5.com/signin");
//        webDriver.Implicitwait();
		Thread.sleep(30000);
		webDriver.SendKeys(webDriver.getwebelement("//*[@name='userName']"), "testottplatform@gmail.com");
		//*[@name='password']
		webDriver.SendKeys(webDriver.getwebelement("//*[@name='password']"), "360@Logica");
		webDriver.Clickon(webDriver.getwebelement("//button//span[text()='Login']"));
		Thread.sleep(10000);
		webDriver.Clickon(webDriver.getwebelement("//*[@data-tooltip='Search']"));
		webDriver.SendKeys(webDriver.getwebelement("//*[@id='searchInput']"), "Tech Conversations with My dad");
		webDriver.Clickon(webDriver.getwebelement("//*[@class='searchListingNewsWrap']//a"));
		webDriver.Clickon(webDriver.getwebelement("//*[@class='iconDiv']//a"));
		Thread.sleep(5000);
        while(webDriver.isElementPresent("//*[@id='adsSeekBar']"))
		{
			Thread.sleep(1000);
		}
		hovertoVideoPlayer();
		//hoverVideoPlayer();

		webDriver.Clickon(webDriver.getwebelement("//*[@aria-label='Pause']"));

		while(!webDriver.getwebelement("//*[@class='playkit-time-display']/span").getText().equals("00:00"))
		{
			webDriver.Clickon(webDriver.getwebelement("//*[@aria-label='Seek backwards']"));
			Thread.sleep(500);

		}
		webDriver.Clickon(webDriver.getwebelement("//*[@aria-label='Play']"));

		String playedTime=webDriver.pollCurrentTime( "playkit-time-display", "01:20","5:00");

		//webDriver.javascriptButtonClick(webDriver.getwebelement("//*[text()='Watchlist']"));
		System.out.println("Time in Chrome-"+playedTime);
		return playedTime;
	}


	public  boolean compare(String webTimeStamp, String androidTimeStamp) {
		int result = (Integer.valueOf(webTimeStamp.split(":")[0]) * 60 + Integer.valueOf(webTimeStamp.split(":")[1])) - (Integer.valueOf(androidTimeStamp.split(":")[0]) * 60 + Integer.valueOf(androidTimeStamp.split(":")[1]));
		if ((result >= 0 && result <= 40)) {
			return true;
		} else {

			return false;
		}
	}

	public String ElapseTime() throws Exception {
		System.out.println(VideoName);
		hoverVideoPlayer();
		String Time = webDriver.getText("//*[@data-uia='controls-time-remaining']");

		return Time;

	}
	public void compairTimes(Double Difference) throws Exception {
		if (Difference > 1 || Difference < -1) {
			Assert.assertTrue(false, "The Video Timeframe is not in Sync");
			ExtentTestManager.getTest().log(LogStatus.FAIL,"The Video Timeframe is not in Sync");

		} else {
			Assert.assertTrue(true, "The Video Timeframe is in Sync");
			ExtentTestManager.getTest().log(LogStatus.PASS,"The Video Timeframe is in Sync");
		}
	}
}
