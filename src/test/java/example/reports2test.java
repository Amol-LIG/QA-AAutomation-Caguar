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

public class reports2test {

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
    public void SeeTheTripsReportsTest() throws IOException, InterruptedException {
        reports2 reports2 = new reports2(driver);

<<<<<<< HEAD
        reports2.enterUsername("discretalfms@gmail.com");
=======
        reports2.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        reports2.enterPassword("Leader@123");
        reports2.clickLogin();
        Thread.sleep(2000);
        reports2.clickOnTheReports();
        Thread.sleep(1000);
<<<<<<< HEAD
        reports2.clickOnTheTripsReports();
=======

        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(8) > a"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
>>>>>>> 29fdec5 (new test)
        Thread.sleep(1000);
        reports2.clickOnTheDevice();
        Thread.sleep(1000);
        reports2.SelectOnTheDevice();
        Thread.sleep(1000);
<<<<<<< HEAD
        reports2.ClickOnTheTime();
        Thread.sleep(1000);
        reports2.SelectOnTheTime();
        Thread.sleep(1000);
=======
        reports2.ClickOnTheAgainDevice();
        Thread.sleep(2000);
        reports2.ClickOnTheTime();
        Thread.sleep(1000);
        reports2.SelectOnTheTime();
        Thread.sleep(2000);
>>>>>>> 29fdec5 (new test)
        reports2.ClickOnTheShow();

    }

    @Test
    public void SeeTheVechileReportsTest() throws IOException, InterruptedException {
        reports2 reports2 = new reports2(driver);

<<<<<<< HEAD
        reports2.enterUsername("discretalfms@gmail.com");
=======
        reports2.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        reports2.enterPassword("Leader@123");
        reports2.clickLogin();
        Thread.sleep(2000);
        reports2.clickOnTheReports();
        Thread.sleep(1000);

<<<<<<< HEAD
        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(9) > a"));
=======
        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(7) > a"));
>>>>>>> 29fdec5 (new test)

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
        Thread.sleep(1000);
        reports2.ClickOnTheUnitGroup();
        Thread.sleep(1000);
        reports2.SelectTheUnitGroup();
        Thread.sleep(1000);
        reports2.AgainclickOnTheDeviceManagment();

        Thread.sleep(1000);
        reports2.CClickOnTheTime();
        Thread.sleep(1000);
        reports2.SelectTTime();
//        Thread.sleep(1000);
//        reports2.ClickOnTheSummery();
//        Thread.sleep(1000);
//
//
//        reports2.SelectTheSummery();
//        reports2.AgainclickOnTheDeviceManagment();
//        Thread.sleep(1000);
        reports2.ClickOnTheShow();

    }
    @Test
    public void SeeTheStopsReportsTest() throws IOException, InterruptedException {
        reports2 reports2 = new reports2(driver);

<<<<<<< HEAD
        reports2.enterUsername("discretalfms@gmail.com");
=======
        reports2.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        reports2.enterPassword("Leader@123");
        reports2.clickLogin();
        Thread.sleep(2000);
        reports2.clickOnTheReports();
        Thread.sleep(1000);

<<<<<<< HEAD
        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(10) > a"));
=======
        WebElement hiddenElement = driver.findElement(By.cssSelector("div[aria-label='Stops'] a[class='MuiButtonBase-root MuiListItemButton-root MuiListItemButton-gutters MuiListItemButton-root MuiListItemButton-gutters css-2wpwt4']"));
>>>>>>> 29fdec5 (new test)

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
        Thread.sleep(1000);
        reports2.clickOnTheDevice();
        Thread.sleep(1000);
        reports2.SelectOnTheDevice();
        Thread.sleep(1000);
        reports2.ClickOnTheTime();
        Thread.sleep(1000);
        reports2.SelectOnTheTime();
        Thread.sleep(1000);
        reports2.ClickOnTheShow();
    }

    @Test
    public void SeeTheSummeryReportsTest() throws IOException, InterruptedException {
        reports2 reports2 = new reports2(driver);

<<<<<<< HEAD
        reports2.enterUsername("discretalfms@gmail.com");
=======
        reports2.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        reports2.enterPassword("Leader@123");
        reports2.clickLogin();
        Thread.sleep(2000);
        reports2.clickOnTheReports();
        Thread.sleep(1000);

<<<<<<< HEAD
        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(11) > a"));
=======
        WebElement hiddenElement = driver.findElement(By.cssSelector("div[aria-label='Summary'] a[class='MuiButtonBase-root MuiListItemButton-root MuiListItemButton-gutters MuiListItemButton-root MuiListItemButton-gutters css-2wpwt4']"));
>>>>>>> 29fdec5 (new test)

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
        Thread.sleep(1000);
        reports2.ClickOnTheUnitGroup();
        Thread.sleep(1000);
        reports2.SelectTheUnitGroup();
        Thread.sleep(1000);
        reports2.AgainclickOnTheDeviceManagment();

  Thread.sleep(1000);
        reports2.CClickOnTheTime();
        Thread.sleep(1000);
        reports2.SelectTTime();
//        Thread.sleep(1000);
//        reports2.ClickOnTheSummery();
//        Thread.sleep(1000);
//
//
//        reports2.SelectTheSummery();
//        reports2.AgainclickOnTheDeviceManagment();
//        Thread.sleep(1000);
        reports2.ClickOnTheShow();

    }

    @Test
    public void SeeTheChartReportsTest() throws IOException, InterruptedException {
        reports2 reports2 = new reports2(driver);

<<<<<<< HEAD
        reports2.enterUsername("discretalfms@gmail.com");
=======
        reports2.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        reports2.enterPassword("Leader@123");
        reports2.clickLogin();
        Thread.sleep(2000);
        reports2.clickOnTheReports();
        Thread.sleep(1000);

<<<<<<< HEAD
        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(12) > a"));
=======
        WebElement hiddenElement = driver.findElement(By.cssSelector("div[aria-label='Chart'] a[class='MuiButtonBase-root MuiListItemButton-root MuiListItemButton-gutters MuiListItemButton-root MuiListItemButton-gutters css-2wpwt4']"));
>>>>>>> 29fdec5 (new test)

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
        Thread.sleep(1000);
        reports2.clickOnTheDevice();
        Thread.sleep(1000);
        reports2.SelectOnTheDevice();
        Thread.sleep(1000);
<<<<<<< HEAD
        reports2.ClickOnTheTime();
=======
        reports2.ClickOnTheChartTime();
>>>>>>> 29fdec5 (new test)
        Thread.sleep(1000);
        reports2.SelectOnTheTime();
        Thread.sleep(1000);
        reports2.ClickOnTheShow();


    }

    @Test
    public void SeeTheReplayReportsTest() throws IOException, InterruptedException {
        reports2 reports2 = new reports2(driver);

<<<<<<< HEAD
        reports2.enterUsername("discretalfms@gmail.com");
=======
        reports2.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        reports2.enterPassword("Leader@123");
        reports2.clickLogin();
        Thread.sleep(2000);
        reports2.clickOnTheReports();
        Thread.sleep(1000);

<<<<<<< HEAD
        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(13) > a"));
=======
        WebElement hiddenElement = driver.findElement(By.cssSelector("div[aria-label='Replay'] a[class='MuiButtonBase-root MuiListItemButton-root MuiListItemButton-gutters MuiListItemButton-root MuiListItemButton-gutters css-2wpwt4']"));
>>>>>>> 29fdec5 (new test)

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
        Thread.sleep(1000);
        reports2.clickOnTheDevice();
        Thread.sleep(1000);
        reports2.SelectOnTheDevice();
        Thread.sleep(1000);
<<<<<<< HEAD
        reports2.ClickOnTheTime();
=======
        reports2.ClickOnTheChartTime();
>>>>>>> 29fdec5 (new test)
        Thread.sleep(1000);
        reports2.SelectOnTheTime();
        Thread.sleep(1000);
        reports2.ClickOnTheShow();
    }


    @Test
    public void SeeTheLogReportsTest() throws IOException, InterruptedException {
        reports2 reports2 = new reports2(driver);

<<<<<<< HEAD
        reports2.enterUsername("discretalfms@gmail.com");
=======
        reports2.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        reports2.enterPassword("Leader@123");
        reports2.clickLogin();
        Thread.sleep(2000);
        reports2.clickOnTheReports();
        Thread.sleep(1000);

        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(5) > div:nth-child(1) > a"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
    }

    @Test
    public void SeeTheScheduleReportsTest() throws IOException, InterruptedException {
        reports2 reports2 = new reports2(driver);

<<<<<<< HEAD
        reports2.enterUsername("discretalfms@gmail.com");
=======
        reports2.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        reports2.enterPassword("Leader@123");
        reports2.clickLogin();
        Thread.sleep(2000);
        reports2.clickOnTheReports();
        Thread.sleep(1000);

        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(5) > div:nth-child(2) > a"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
    }

    @Test
    public void DeleteTheScheduleReportsTest() throws IOException, InterruptedException {
        reports2 reports2 = new reports2(driver);

<<<<<<< HEAD
        reports2.enterUsername("discretalfms@gmail.com");
=======
        reports2.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        reports2.enterPassword("Leader@123");
        reports2.clickLogin();
        Thread.sleep(2000);
        reports2.clickOnTheReports();
        Thread.sleep(1000);

        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(5) > div:nth-child(2) > a"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
        Thread.sleep(1000);
<<<<<<< HEAD
        reports2.DeleteTheshecudleReport();
=======
       // reports2.DeleteTheshecudleReport();
>>>>>>> 29fdec5 (new test)
    }




    @Test
    public void SeeTheStasticsReportsTest() throws IOException, InterruptedException {
        reports2 reports2 = new reports2(driver);

<<<<<<< HEAD
        reports2.enterUsername("discretalfms@gmail.com");
=======
        reports2.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        reports2.enterPassword("Leader@123");
        reports2.clickLogin();
        Thread.sleep(2000);
        reports2.clickOnTheReports();
        Thread.sleep(1000);

        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(5) > div:nth-child(3) > a"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
        Thread.sleep(1000);
        reports2.clickOnTheDevice();
        Thread.sleep(1000);
        reports2.SelectOnTheDevice();
        Thread.sleep(1000);
          reports2.ClickOnTheShow();

    }

<<<<<<< HEAD
=======
    @Test
    public void SeeTheWorkersManagmentReportReportsTest() throws IOException, InterruptedException {
        reports2 reports2 = new reports2(driver);

        reports2.enterUsername("Admin");
        reports2.enterPassword("Leader@123");
        reports2.clickLogin();
        Thread.sleep(2000);
        reports2.clickOnTheReports();
        Thread.sleep(1000);

        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(5) > div:nth-child(3) > a"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
    }

>>>>>>> 29fdec5 (new test)
    @AfterMethod
    public void teardown() {
        driver.quit();
    }




}





