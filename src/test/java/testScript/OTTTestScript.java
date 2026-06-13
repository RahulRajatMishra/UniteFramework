package testScript;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import utils.DataReader;
import utils.TestInfo;
import utils.driver;

public class OTTTestScript  extends driver {

    @Parameters("Browser")
    @TestInfo(testCaseId="TestId", testCaseDescription ="TestDes", US_ID="US1234", US_Des="US Des")
    @Test(groups = {"web"},dataProvider="AllData",dataProviderClass = DataReader.class)
    public void Run_using_Web(Object[][] Data) throws Exception
    {
      // OTTPageHelper.get().Get_video_play_time(Data);
//      String Andrroid_play_time=  OTTPageHelper.get().Android_play_Time();
//      OTTPageHelper.get().Compare_Time(web_play_time,Andrroid_play_time);
        System.out.println("test1");
    }

//    @Parameters("Browser")
//    @TestInfo(testCaseId="TestId1", testCaseDescription ="TestDes1", US_ID="US1235", US_Des="US Des1")
//    @Test(groups = { "web"})
//    public void Run_using_Web1(String Browser) throws Exception
//    {
////     OTTPageHelper.get().Get_video_play_time();
////      String Andrroid_play_time=  OTTPageHelper.get().Android_play_Time();
////      OTTPageHelper.get().Compare_Time(web_play_time,Andrroid_play_time);
//
////        Assert.assertEquals("Actual","Expected", "Not Matched");
////        System.out.println("test1");
//    }



}
