package example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class reportstest {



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
<<<<<<< HEAD
=======


>>>>>>> 29fdec5 (new test)
    }
//    void launchBrowser() {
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
    public void ClickOnTheReportsTest() throws IOException, InterruptedException {
        reports reports=new reports(driver);

<<<<<<< HEAD
        reports.enterUsername("discretalfms@gmail.com");
=======
        reports.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        reports.enterPassword("Leader@123");
        reports.clickLogin();
        Thread.sleep(2000);
        reports.clickOnTheReports();
        Thread.sleep(1000);

    }

    @Test
    public void SeeTheCombinedReportsTest() throws IOException, InterruptedException {
        reports reports=new reports(driver);

<<<<<<< HEAD
        reports.enterUsername("discretalfms@gmail.com");
=======
        reports.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        reports.enterPassword("Leader@123");
        reports.clickLogin();
        Thread.sleep(2000);
        reports.clickOnTheReports();
        Thread.sleep(1000);
        reports.clickOnTheDeviceManagment();
        Thread.sleep(1000);
        reports.SelectTheDeviceManagment();
        Thread.sleep(1000);
        reports.AgainclickOnTheDeviceManagment();
        Thread.sleep(1000);
<<<<<<< HEAD
reports.clickOnUnitGroup();
        Thread.sleep(1000);
        reports.SelectTheUnitGroup();
        Thread.sleep(1000);
        reports.AgainclickOnTheDeviceManagment();
=======
//         reports.clickOnUnitGroup();
//        Thread.sleep(1000);
//        reports.SelectTheUnitGroup();
//        Thread.sleep(1000);
//
//        reports.ClickOnTheAgainDevice();
>>>>>>> 29fdec5 (new test)
        Thread.sleep(1000);
        reports.clickOnTheCreatedTime();
        Thread.sleep(1000);
        reports.SelectTheCreatedTime();
        Thread.sleep(1000);
<<<<<<< HEAD
=======


>>>>>>> 29fdec5 (new test)
        reports.ClickOnTheShow();

    }

    @Test
    public void SeeTheRouteReportsTest() throws IOException, InterruptedException {
        reports reports=new reports(driver);

<<<<<<< HEAD
        reports.enterUsername("discretalfms@gmail.com");
=======
        reports.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        reports.enterPassword("Leader@123");
        reports.clickLogin();
        Thread.sleep(2000);
        reports.clickOnTheReports();
        Thread.sleep(1000);
        reports.ClickOnTheRouteReports();
        Thread.sleep(1000);

<<<<<<< HEAD
        reports.clickOnTheDeviceManagment();
        Thread.sleep(1000);

        reports.SelectTheDeviceManagment();
=======
        reports.ClickOnTheDeviceManagmentInRoute();
        Thread.sleep(1000);

        reports.SelectTheDeviceManagmentInRoute();
>>>>>>> 29fdec5 (new test)
        Thread.sleep(1000);
        reports.AgainclickOnTheDeviceManagment();
        Thread.sleep(1000);
       reports.AgainClickCreatedTheTime();
        Thread.sleep(1000);
        reports.AgainSelectTheTime();


        Thread.sleep(1000);
        reports.ClickOnTheShow();


    }


    @Test
    public void SeeTheEventReportsTest() throws IOException, InterruptedException {
        reports reports = new reports(driver);

<<<<<<< HEAD
        reports.enterUsername("discretalfms@gmail.com");
=======
        reports.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        reports.enterPassword("Leader@123");
        reports.clickLogin();
        Thread.sleep(2000);
        reports.clickOnTheReports();
        Thread.sleep(1000);
        reports.ClickOnTheEventReport();
        Thread.sleep(1000);
        reports.ClickOnTheDevice();
        Thread.sleep(1000);
        reports.SelectOnTheDevice();
        Thread.sleep(1000);
        reports.ClickOnTheEventTime();
        Thread.sleep(1000);
        reports.SelectOnTheEventTime();
        Thread.sleep(1000);
        reports.ClickOnTheShow();
    }


    @Test
    public void SeeThePeriodOfPresenceReportsTest() throws IOException, InterruptedException {
        reports reports = new reports(driver);

<<<<<<< HEAD
        reports.enterUsername("discretalfms@gmail.com");
=======
        reports.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        reports.enterPassword("Leader@123");
        reports.clickLogin();
        Thread.sleep(2000);
        reports.clickOnTheReports();
        Thread.sleep(1000);
        reports.ClickOnThePresenceofPeriodReport();
        Thread.sleep(1000);
        reports.ClickOnTheDevice();
        Thread.sleep(1000);
        reports.SelectOnTheDevice();
        Thread.sleep(1000);
        reports.ClickOnTheEventTime();
        Thread.sleep(1000);
        reports.SelectOnTheEventTime();
        Thread.sleep(1000);
        reports.ClickOnTheShow();

    }

<<<<<<< HEAD
    @Test
    public void SeeTheContainerMovementReportsTest() throws IOException, InterruptedException {
        reports reports = new reports(driver);

        reports.enterUsername("discretalfms@gmail.com");
=======
//    @Test
//    public void SeeTheWorkersManagmentReportsTest() throws IOException, InterruptedException {
//        reports reports = new reports(driver);
//
//        reports.enterUsername("Admin");
//        reports.enterPassword("Leader@123");
//        reports.clickLogin();
//        Thread.sleep(2000);
//        reports.clickOnTheReports();
//        Thread.sleep(1000);
//
//        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(5) > div:nth-child(3) > a"));
//
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("arguments[0].click();", hiddenElement);
////        Thread.sleep(1000);
////        reports.ClickOnTheDevice();
////        Thread.sleep(1000);
////reports.selectthecontaibermovementdevices();
////       // reports.SelectOnTheDevice();
////        Thread.sleep(1000);
////        reports.AgainclickOnTheDeviceManagment();
////        Thread.sleep(1000);
////     reports.ClickOnTheEventTime();
////        Thread.sleep(1000);
////        reports.selectthecontainerfortheContainerMovement();
////        Thread.sleep(1000);
////        reports.AgainclickOnTheDeviceManagment();
////       // reports.SelectOnTheEventTime();
////        Thread.sleep(1000);
////        reports.ClickOnTheShow();
//
//    }
    @Test
    public void SeeTheMarkersEventReportsTest() throws IOException, InterruptedException {
        reports reports = new reports(driver);

        reports.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        reports.enterPassword("Leader@123");
        reports.clickLogin();
        Thread.sleep(2000);
        reports.clickOnTheReports();
        Thread.sleep(1000);
<<<<<<< HEAD
        reports.ClickOnContainerMovement();
        Thread.sleep(1000);
        reports.ClickOnTheDevice();
        Thread.sleep(1000);
reports.selectthecontaibermovementdevices();
       // reports.SelectOnTheDevice();
        Thread.sleep(1000);
        reports.AgainclickOnTheDeviceManagment();
        Thread.sleep(1000);
     reports.ClickOnTheEventTime();
        Thread.sleep(1000);
        reports.selectthecontainerfortheContainerMovement();
        Thread.sleep(1000);
        reports.AgainclickOnTheDeviceManagment();
       // reports.SelectOnTheEventTime();
        Thread.sleep(1000);
        reports.ClickOnTheShow();

    }
    @Test
    public void SeeTheContainersEventReportsTest() throws IOException, InterruptedException {
        reports reports = new reports(driver);

        reports.enterUsername("discretalfms@gmail.com");
        reports.enterPassword("Leader@123");
        reports.clickLogin();
        Thread.sleep(2000);
        reports.clickOnTheReports();
        Thread.sleep(1000);
        reports.ClickOnTheContainerEventReport();
=======


        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(6) > a"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
>>>>>>> 29fdec5 (new test)
        Thread.sleep(1000);
        reports.ClickOnTheDevice();
        Thread.sleep(1000);
        reports.SelectOnTheDevice();
        Thread.sleep(1000);
        reports.ClickOnTheEventTime();
        Thread.sleep(1000);
        reports.SelectTheContainerTime();
        Thread.sleep(1000);
        reports.ClickOnTheShow();

    }

    @Test
<<<<<<< HEAD
    public void SeeTheContainerStatusReportsTest() throws IOException, InterruptedException {
        reports reports = new reports(driver);

        reports.enterUsername("discretalfms@gmail.com");
=======
    public void SeeTheMarkersMovementReportsReportsTest() throws IOException, InterruptedException {
        reports reports = new reports(driver);

        reports.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        reports.enterPassword("Leader@123");
        reports.clickLogin();
        Thread.sleep(2000);
        reports.clickOnTheReports();
        Thread.sleep(1000);
<<<<<<< HEAD
        reports.ClickOnTheContainerStatusReport();
=======
        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(5) > a"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
>>>>>>> 29fdec5 (new test)
        Thread.sleep(1000);
        reports.ClickOnTheZones();
        Thread.sleep(1000);
        reports.SelectOnTheZones();
        Thread.sleep(1000);
        reports.AgainclickOnTheDeviceManagment();
        Thread.sleep(1000);
       reports.ClickOnTheContainerType();
        Thread.sleep(1000);
         reports.SelectOnTheContainerType();
        Thread.sleep(1000);
        reports.AgainclickOnTheDeviceManagment();
//        Thread.sleep(1000);
//        reports.ClickOnTheContainer();
//        Thread.sleep(1000);
//        reports.SelectOnTheContainer();
//        Thread.sleep(1000);
//

       // reports.AgainClickOnTheContainer();
        Thread.sleep(1000);
       // reports.ClickOnTheContainer();
        reports.ClickOnTheShow();

    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }

}
