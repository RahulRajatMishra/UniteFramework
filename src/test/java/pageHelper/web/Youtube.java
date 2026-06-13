package pageHelper.web;

import Reporter.ExtentTestManager;
import com.relevantcodes.extentreports.LogStatus;
import core.baseDriverHelper;
import core.webHelper;
import org.apache.commons.io.FileUtils;
import org.apache.pdfbox.io.IOUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.AudioUtils;
import utils.driver;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Base64;

public class Youtube {

    private WebDriver driver;
    private static final String videoUrl = "https://www.youtube.com/watch?v=0gzT4AF4Rwg";
    private static final By videoElement = By.cssSelector(".html5-main-video");
    private static final By playButton = By.cssSelector("button.ytp-play-button");
    private static final By fullScreen = By.cssSelector("button.ytp-fullscreen-button");
    private static final By currentPlayTime = By.cssSelector("span.ytp-time-current");
    private static final By settingsIcon = By.cssSelector("button.ytp-settings-button");
    private static final By VideoArea = By.cssSelector("div#primary-inner");
    public webHelper webDriver;
    String path = System.getProperty("user.dir");
    WebDriver webdriver;

    public Youtube(WebDriver driver)
    {
        webDriver=new baseDriverHelper(driver);
        webdriver = driver;

    }
    public void initialize() {
        System.setProperty("webdriver.chrome.driver", "lib/chromedriver.exe");
        System.setProperty("logback.configurationFile", System.getProperty("user.dir") + "/logback.xml");
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.setBinary("C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe");

        chromeOptions.addArguments(Arrays.asList("--log-level=OFF", "--silent", "--headless=true"));
        driver = new ChromeDriver(chromeOptions);
        driver.manage().window().fullscreen();

    }

    public void openVideo() throws Exception {
        webdriver.get(videoUrl);
        Thread.sleep(1000);
//        if(webdriver.findElements(By.xpath("//button[@title='Full screen (f)']")).size()>0)
//        {
//            webDriver.Clickon(webDriver.getwebelement("//button[@title='Full screen (f)']"));
//            for(int i =1;i<50;i++)
//            {
//                try {
//                    webDriver.getwebelement("//button[@title='Exit full screen (f)']").isDisplayed();
//                    break;
//                } catch (Exception e) {
//                    // TODO: handle exception
//                    Thread.sleep(10);
//                }
//            }
//        }
//        WebElement playButtonEle = waitForPlayButton();
//        if(playButtonEle.getAttribute("title").contains("Pause")) {
//            Actions action = new Actions(webdriver);
//            action.sendKeys("k").build().perform();
//            Thread.sleep(2000);
//        }
    }

    public void close() {
        webdriver.quit();
    }


    public void playVideo() {
        try {
            if (!isVideoPlaying()) {
                clickPlayButton();
            }
        } catch (Exception e) {

        }
    }

    public void pauseVideo() {
        try {
            if (isVideoPlaying()) {
                clickPlayButton();
                 }
            Thread.sleep(1000);
            String Screenshotdata=((TakesScreenshot)webdriver).
                    getScreenshotAs(OutputType.BASE64);
            String base64Screenshot = "data:image/png;base64,"+Screenshotdata;
            ExtentTestManager.getTest().log(LogStatus.INFO,"Current Frame Screenshot"+
            ExtentTestManager.getTest().addBase64ScreenShot(base64Screenshot));

        } catch (Exception e) {

        }
    }

    public Integer getCurrentTimeInSeconds() {
        try {
            hoverVideoPlayer();
            return Integer.valueOf(webdriver.findElement(currentPlayTime).getText().split(":")[1]);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    public Integer getCurrentTimeInSecond() {
        try {

            return Integer.valueOf(webdriver.findElement(currentPlayTime).getText().split(":")[1]);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    public String getVideoFrame() {
        try {
            String Screenshotdata=((TakesScreenshot)webdriver).getScreenshotAs(OutputType.BASE64);
            return Screenshotdata;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public String getVideoFrameOnly() throws InterruptedException {
        Thread.sleep(2000);
        try {
            File Screenshotdata=((TakesScreenshot)webdriver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(Screenshotdata, new File("Actual_Image.PNG"));

            BufferedImage fullScreen = ImageIO.read(Screenshotdata);

            //Find location of the webelement logo on the page
           WebElement logo=webdriver.findElement(VideoArea);
            Point location = logo.getLocation();

            //Find width and height of the located element logo
            int width = 640;
            int height = 300;

            //cropping the full image to get only the logo screenshot
            BufferedImage logoImage = fullScreen.getSubimage(53, 80,
                    680, 300);
            ImageIO.write(logoImage, "png", Screenshotdata);

            //Save cropped Image at destination location physically.
            FileUtils.copyFile(Screenshotdata, new File("particularElementScreenshot.PNG"));

            //DatatypeConverter.printBase64Binary(Screenshotdata.toByteArray());
            InputStream iSteamReader = new FileInputStream("particularElementScreenshot.PNG");
            byte[] imageBytes = IOUtils.toByteArray(iSteamReader);
            String base64 = Base64.getEncoder().encodeToString(imageBytes);
            return base64;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public void setPlaybackSpeed(double  speed) {
        try {
            hoverVideoPlayer();
            webdriver.findElement(settingsIcon).click();
            WebElement playBackOption = waitForElementToBeDisplayed(By.xpath(".//*[contains(@class,'ytp-menuitem-label')][text()='Playback speed']"));
            playBackOption.click();
            WebElement playBackSpeed = waitForElementToBeDisplayed(By.xpath(String.format(".//*[contains(@class,'ytp-menuitem-label')][text()='%s']", speed)));
            playBackSpeed.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean isVideoPlaying(WebElement playButtonEle) {
        return playButtonEle.getAttribute("title").contains("Pause");
    }

    public boolean isVideoPlaying() {
        return isVideoPlaying(webdriver.findElement(playButton));
    }

    private void clickPlayButton() {
        WebElement playButtonEle = waitForPlayButton();
        playButtonEle.click();
//        WebElement fullsButtonEle = waitForFullscreeButton();
//        fullsButtonEle.click();
    }


    private WebElement waitForPlayButton() {
        return new WebDriverWait(webdriver, 30)
                .until(ExpectedConditions.presenceOfElementLocated(playButton));
    }
    private WebElement waitForFullscreeButton() {
        return new WebDriverWait(webdriver, 30)
                .until(ExpectedConditions.presenceOfElementLocated(fullScreen));
    }

    private WebElement waitForElementToBeDisplayed(By locator) {
        WebElement element = new WebDriverWait(webdriver, 30)
                .until(ExpectedConditions.presenceOfElementLocated(locator));
        new WebDriverWait(webdriver, 30)
                .until(ExpectedConditions.visibilityOf(element));
        return element;
    }

    private WebElement waitForControlsToBeDisplayed() {
        return waitForElementToBeDisplayed(playButton);
    }

    public void hoverVideoPlayer() {
        new Actions(webdriver).moveToElement(webdriver.findElement(videoElement)).perform();
        new Actions(webdriver).moveToElement(webdriver.findElement(videoElement)).perform();
        waitForControlsToBeDisplayed();
    }
    public void PrintonLog(String Expected,String Actual) {
        ExtentTestManager.getTest().log(LogStatus.INFO,"Expected Text on Frame - "+Expected+" || Actula Text on Frame - "+Actual);
    }
}
