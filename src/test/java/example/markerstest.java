package example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class markerstest {

//
//
//   // WebDriver driver = new ChromeDriver();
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
    public void ClickOnTheMarkersTest() throws IOException, InterruptedException
    {
        Markers markers=new Markers(driver);
        markers.enterUsername("Admin");
        markers.enterPassword("Leader@123");
        markers.clickLogin();
        Thread.sleep(1000);
        markers.clickOnSetting();
        Thread.sleep(1000);
        markers.clickOnTheAddMarkers();

    }

    @Test
    public void CreateTheMarkersTest() throws IOException, InterruptedException
    {
        Markers markers=new Markers(driver);
        markers.enterUsername("Admin");
        markers.enterPassword("Leader@123");
        markers.clickLogin();
        Thread.sleep(1000);
        markers.clickOnSetting();
        Thread.sleep(3000);
        markers.clickOnTheAddMarkers();
        Thread.sleep(1000);
        markers.clickOnTheCreateContainers();
        Thread.sleep(1000);
        markers.EnterTheIdentifier("73");
        Thread.sleep(1000);
        markers.EnterTheLatitude("3.99");
        Thread.sleep(1000);
        markers.EnterTheLongitude("3.8");
        Thread.sleep(1000);
        markers.EnterTheDistictName("kerala");
        Thread.sleep(1000);
//        conatiner1.EnterTheSerialNumber("7777");
//        Thread.sleep(1000);
//        conatiner1.EnterTheTagNumber("8888");
//
//        Thread.sleep(1000);
//        conatiner1.clickOnTheContainersType();
//        Thread.sleep(1000);
//        conatiner1.SelectOnTheContainersType();
//        Thread.sleep(1000);
//        conatiner1.ClickOnTheContractors();
//        Thread.sleep(1000);
//        conatiner1.SelectTheContractors();
//        Thread.sleep(1000);
//        containers.ClickOnTheZones();
//        Thread.sleep(1000);
//        containers.SelectTheZones();
//        Thread.sleep(1000);
        markers.ClickOnTheSave();
    }
    @Test
    public void SeeTheMarkersStatusTest() throws IOException, InterruptedException {
        Markers markers=new Markers(driver);
        markers.enterUsername("Admin");
        markers.enterPassword("Leader@123");
        markers.clickLogin();
        Thread.sleep(1000);
        markers.clickOnSetting();
        Thread.sleep(1000);
        markers.clickOnTheAddMarkers();
        Thread.sleep(1000);
        markers.ClickOnTheMarkersStatus();
    }
    @Test
    public void EditTheMarkersTest() throws IOException, InterruptedException {
        Markers markers=new Markers(driver);
        markers.enterUsername("Admin");
        markers.enterPassword("Leader@123");
        markers.clickLogin();
        Thread.sleep(1000);
        markers.clickOnSetting();
        Thread.sleep(1000);
        markers.clickOnTheAddMarkers();
        Thread.sleep(1000);
        markers.ClickOnTheEdit();
        Thread.sleep(2000);
//        containers.ClickOnTheZones();
//        Thread.sleep(1000);
//        containers.SelectTheZones();
//        conatiner1.ClearEnterTheDistictName();
//        Thread.sleep(1000);
//        conatiner1.ClearEnterTheDistictName();
//        Thread.sleep(1000);
//           conatiner1.EnterTheDistictName("kerala");
//        Thread.sleep(1000);
        markers.ClickOnTheSave();
    }
    @Test
    public void DeleteTheMarkersTest() throws IOException, InterruptedException {
        Markers markers=new Markers(driver);
        markers.enterUsername("Admin");
        markers.enterPassword("Leader@123");
        markers.clickLogin();
        Thread.sleep(1000);
        markers.clickOnSetting();
        Thread.sleep(1000);
        markers.clickOnTheAddMarkers();
        Thread.sleep(1000);
         markers.DeleteTheMarkers();
        Thread.sleep(1000);
//containers.ClickOnTheRemove();
    }
    @Test
    public void FilterMarkersTest() throws IOException, InterruptedException {
            Markers markers=new Markers(driver);
        markers.enterUsername("Admin");
            markers.enterPassword("Leader@123");
            markers.clickLogin();
            Thread.sleep(1000);
            markers.clickOnSetting();
            Thread.sleep(1000);
            markers.clickOnTheAddMarkers();
            Thread.sleep(1000);
            markers.ClickOnTheFilterContainer();
        Thread.sleep(1000);
            markers.ClickOnTheFilterStatus();
        Thread.sleep(1000);
            markers.ClickOnTheSelectFull();
        Thread.sleep(1000);
            markers.ClickOnTheFilterArrow();
        Thread.sleep(1000);
            markers.AgainClickOnTheFilter();

    }
    @Test
    public void ClearFilterMarkersTest() throws IOException, InterruptedException {
        Markers markers=new Markers(driver);
        markers.enterUsername("Admin");
        markers.enterPassword("Leader@123");
        markers.clickLogin();
        Thread.sleep(1000);
        markers.clickOnSetting();
        Thread.sleep(1000);
        markers.clickOnTheAddMarkers();
        Thread.sleep(1000);
        markers.ClickOnTheFilterContainer();
        Thread.sleep(1000);
        markers.ClickOnTheFilterStatus();
        Thread.sleep(1000);
        markers.ClickOnTheSelectFull();
        Thread.sleep(1000);
        markers.ClickOnTheFilterArrow();
        Thread.sleep(1000);
        markers.AgainClickOnTheFilter();
        Thread.sleep(1000);
        markers.ClickOnTheFilterContainer();
        Thread.sleep(1000);
//        containers.ClickOnTheClearFilter();
//        Thread.sleep(1000);
    }
    @Test
    public void SelectTheCreatedTimeTest() throws IOException, InterruptedException {
        Markers markers=new Markers(driver);
        markers.enterUsername("Admin");
        markers.enterPassword("Leader@123");
        markers.clickLogin();
        Thread.sleep(1000);
        markers.clickOnSetting();
        Thread.sleep(1000);
        markers.clickOnTheAddMarkers();
        Thread.sleep(1000);
        markers.ClickOnTheCreatedTime();
        Thread.sleep(1000);
        markers.SelectOnTheCreatedTime();
    }
    @Test
    public void SearchTheMarkersTest() throws IOException, InterruptedException {
        Markers markers=new Markers(driver);
        markers.enterUsername("Admin");
        markers.enterPassword("Leader@123");
        markers.clickLogin();
        Thread.sleep(1000);
        markers.clickOnSetting();
        Thread.sleep(1000);
        markers.clickOnTheAddMarkers();
        Thread.sleep(1000);
        markers.SearchTheContainer("2222222222");

    }
    @Test
    public void ClickTheMarkersLocationTest() throws IOException, InterruptedException {
        Markers markers=new Markers(driver);
        markers.enterUsername("Admin");
        markers.enterPassword("Leader@123");
        markers.clickLogin();
        Thread.sleep(1000);
        markers.clickOnSetting();
        Thread.sleep(1000);
        markers.clickOnTheAddMarkers();
        Thread.sleep(2000);
        markers.ClickOnTheLocation();


    }
    @Test
    public void ClickTheMovingPageTest() throws IOException, InterruptedException {
        Markers markers=new Markers(driver);
        markers.enterUsername("Admin");
        markers.enterPassword("Leader@123");
        markers.clickLogin();
        Thread.sleep(1000);
        markers.clickOnSetting();
        Thread.sleep(1000);
        markers.clickOnTheAddMarkers();
        Thread.sleep(2000);
        markers.ClickOnTheMovingPage();


    }
    @Test
    public void SelectTheZonesTest() throws IOException, InterruptedException {
        Markers markers=new Markers(driver);
        markers.enterUsername("Admin");
        markers.enterPassword("Leader@123");
        markers.clickLogin();
        Thread.sleep(1000);
        markers.clickOnSetting();
        Thread.sleep(1000);
        markers.clickOnTheAddMarkers();
        Thread.sleep(2000);
        markers.ClickOnTheZZones();
        Thread.sleep(1000);
        markers.SelectOnTheZZones();
        Thread.sleep(1000);
        markers.ClickOnTheApply();
    }



    @AfterMethod
    public void teardown() {
        driver.quit();
    }




}
