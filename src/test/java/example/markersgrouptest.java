package example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class markersgrouptest {

//
//
//
//
//    //WebDriver driver = new ChromeDriver();
//
//   public  WebDriver driver ;
//   public WebDriverWait wait;
////    ExtentReports extent;
////   ExtentTest test;
////


protected WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://leader-fms.discretal.com");


    }
//    void launchBrowser()
//    {
//        WebDriverManager.chromedriver().setup();
//
//
//       System.out.println("Chrome binary: " + System.getProperty("webdriver.chrome.driver"));
//
//
//        // Set Chrome options for headless mode
//        ChromeOptions options = new ChromeOptions();
//       options.addArguments("--headless");
//       options.addArguments("--disable-gpu"); // Disable GPU hardware acceleration
//        options.addArguments("--disable-dev-shm-usage"); // Overcome limited resource problems
//        options.addArguments("--no-sandbox"); // Bypass OS security model
//
//
//
//        // Initialize driver with Chrome options
//        driver = new ChromeDriver(options);
//
//
//
//        driver.manage().window().maximize();
//        driver.get("https://leader-fms.discretal.com/login/");
//
//
//    }
//
//
//    @BeforeMethod
//    public void setup() {
////        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("extentReport.html");
////        extent = new ExtentReports();
////        extent.attachReporter(sparkReporter);
////
////        test = extent.createTest("LoginTest", "Verifying login functionality");
//        launchBrowser();
//    }

    @Test
    public void ClickOnTheMarkersGroupTest() throws IOException, InterruptedException
    {
        markersgroup markersgroup=new markersgroup(driver);
        markersgroup.enterUsername("Admin");
        markersgroup.enterPassword("Leader@123");
        markersgroup.clickLogin();
        Thread.sleep(1000);
        markersgroup.clickOnSetting();
        Thread.sleep(1000);
        markersgroup.clickOnMarkersgroup();

    }

    @Test
    public void CreateTheMarkersGroupTest() throws IOException, InterruptedException
    {

        markersgroup markersgroup=new markersgroup(driver);
        markersgroup.enterUsername("Admin");
        markersgroup.enterPassword("Leader@123");
        markersgroup.clickLogin();
        Thread.sleep(1000);
        markersgroup.clickOnSetting();
        Thread.sleep(1000);
        markersgroup.clickOnMarkersgroup();
        Thread.sleep(1000);
        markersgroup.ClickOnCreateMarkersrgroup();
        Thread.sleep(1000);
        markersgroup.EnterTheName("arsan00");
        Thread.sleep(1000);
        markersgroup.ClickOnTheContainerinMarkersgroup();
        Thread.sleep(1000);
        markersgroup.ClickSelectOnTheContainerinMarkersgroup();
        Thread.sleep(2000);
        markersgroup.SelectMarkerinMarkersgroup();
        Thread.sleep(1000);
        markersgroup.SaveSelectMarkerinMarkersgroup();
        Thread.sleep(2000);
        markersgroup.ClickOnTheSave();

    }

    @Test
    public void SearchTheMarkersGroupTest() throws IOException, InterruptedException {
        markersgroup markersgroup=new markersgroup(driver);
        markersgroup.enterUsername("Admin");
        markersgroup.enterPassword("Leader@123");
        markersgroup.clickLogin();
        Thread.sleep(1000);
        markersgroup.clickOnSetting();
        Thread.sleep(1000);
        markersgroup.clickOnMarkersgroup();
        Thread.sleep(1000);
        markersgroup.SearchTheContainerGroup("arsan1");

    }


    @Test
    public void EditTheMarkersGroupTest() throws IOException, InterruptedException {
        markersgroup markersgroup=new markersgroup(driver);
        markersgroup.enterUsername("Admin");
        markersgroup.enterPassword("Leader@123");
        markersgroup.clickLogin();
        Thread.sleep(1000);
        markersgroup.clickOnSetting();
        Thread.sleep(1000);
        markersgroup.clickOnMarkersgroup();
        Thread.sleep(1000);
        markersgroup.ClickOnTheEdit();
        Thread.sleep(1000);
        markersgroup.ClickOnTheSave();

    }


    @Test
    public void DeleteTheMarkersGroupTest() throws IOException, InterruptedException {
        markersgroup markersgroup=new markersgroup(driver);
        markersgroup.enterUsername("Admin");
        markersgroup.enterPassword("Leader@123");
        markersgroup.clickLogin();
        Thread.sleep(1000);
        markersgroup.clickOnSetting();
        Thread.sleep(1000);
        markersgroup.clickOnMarkersgroup();
        Thread.sleep(1000);
        markersgroup.ClickOnTheDelete();
        Thread.sleep(1000);
      //  containergroup.ClickOnTheRemove();

    }


    @AfterMethod
    public void teardown() {
        driver.quit();
    }










}





