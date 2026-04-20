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

public class contractorsmanagmenttest {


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
////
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
    public void ClickOnTheContarctorsManagmentTest() throws IOException, InterruptedException {
        contractorsmanagment contractorsmanagment=new contractorsmanagment(driver);
<<<<<<< HEAD
        contractorsmanagment.enterUsername("discretalfms@gmail.com");
=======
        contractorsmanagment.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        contractorsmanagment.enterPassword("Leader@123");
        contractorsmanagment.clickLogin();
        Thread.sleep(1000);
        contractorsmanagment.clickOnSetting();
        Thread.sleep(1000);

<<<<<<< HEAD
        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(11) > a"));
=======
        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(10) > a"));
>>>>>>> 29fdec5 (new test)
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);


    }


    @Test
    public void CreateTheContarctorsManagmentTest() throws IOException, InterruptedException {
        contractorsmanagment contractorsmanagment=new contractorsmanagment(driver);
<<<<<<< HEAD
        contractorsmanagment.enterUsername("discretalfms@gmail.com");
=======
        contractorsmanagment.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        contractorsmanagment.enterPassword("Leader@123");
        contractorsmanagment.clickLogin();
        Thread.sleep(1000);
        contractorsmanagment.clickOnSetting();
        Thread.sleep(1000);

<<<<<<< HEAD
        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(11) > a"));
=======
        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(10) > a"));
>>>>>>> 29fdec5 (new test)
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
        Thread.sleep(1000);
        contractorsmanagment.clickCreateOntheContractorsmanagment();
        Thread.sleep(1000);
<<<<<<< HEAD
        contractorsmanagment.EnterTheNameContractorsManagment("nanan1");
        Thread.sleep(1000);
contractorsmanagment.EnterTheRegNumber("125586");
        Thread.sleep(1000);
contractorsmanagment.EnterTheIdNumber("13");
        Thread.sleep(1000);
contractorsmanagment.EnterTheTaxNumber("11");
        Thread.sleep(1000);
contractorsmanagment.EnterTheNationality("india");
        Thread.sleep(1000);
contractorsmanagment.EnterTheEmail("ttest@gmail.com");
        Thread.sleep(1000);
=======
        contractorsmanagment.EnterTheNameContractorsManagment("Sherif");
        Thread.sleep(1000);
contractorsmanagment.EnterTheRegNumber("225586");
        Thread.sleep(1000);
//contractorsmanagment.EnterTheIdNumber("13");
//        Thread.sleep(1000);
//contractorsmanagment.EnterTheTaxNumber("11");
//        Thread.sleep(1000);
//contractorsmanagment.EnterTheNationality("india");
//        Thread.sleep(1000);
//contractorsmanagment.EnterTheEmail("ttest@gmail.com");
//        Thread.sleep(1000);
>>>>>>> 29fdec5 (new test)

        contractorsmanagment.ClickOnTheSave();
    }


    @Test
    public void SearchTheContarctorsManagmentTest() throws IOException, InterruptedException {
        contractorsmanagment contractorsmanagment = new contractorsmanagment(driver);
<<<<<<< HEAD
        contractorsmanagment.enterUsername("discretalfms@gmail.com");
=======
        contractorsmanagment.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        contractorsmanagment.enterPassword("Leader@123");
        contractorsmanagment.clickLogin();
        Thread.sleep(1000);
        contractorsmanagment.clickOnSetting();
        Thread.sleep(1000);

<<<<<<< HEAD
        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(11) > a"));
=======
        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(10) > a"));
>>>>>>> 29fdec5 (new test)
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
        Thread.sleep(1000);
contractorsmanagment.SearchTheNameContractorsManagment("nanan1");

    }

    @Test
    public void EditTheContarctorsManagmentTest() throws IOException, InterruptedException {
        contractorsmanagment contractorsmanagment = new contractorsmanagment(driver);
<<<<<<< HEAD
        contractorsmanagment.enterUsername("discretalfms@gmail.com");
=======
        contractorsmanagment.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        contractorsmanagment.enterPassword("Leader@123");
        contractorsmanagment.clickLogin();
        Thread.sleep(1000);
        contractorsmanagment.clickOnSetting();
        Thread.sleep(2000);

<<<<<<< HEAD
        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(11) > a"));
=======
        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(10) > a"));
>>>>>>> 29fdec5 (new test)
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
        Thread.sleep(2000);
        contractorsmanagment.EditTheContractorsManagment();
        Thread.sleep(1000);
        contractorsmanagment.ClickOnTheSave();

    }
    @Test
    public void DeleteTheContarctorsManagmentTest() throws IOException, InterruptedException {
        contractorsmanagment contractorsmanagment = new contractorsmanagment(driver);
<<<<<<< HEAD
        contractorsmanagment.enterUsername("discretalfms@gmail.com");
=======
        contractorsmanagment.enterUsername("Admin");
>>>>>>> 29fdec5 (new test)
        contractorsmanagment.enterPassword("Leader@123");
        contractorsmanagment.clickLogin();
        Thread.sleep(1000);
        contractorsmanagment.clickOnSetting();
        Thread.sleep(1000);

<<<<<<< HEAD
        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(11) > a"));
=======
        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(10) > a"));
>>>>>>> 29fdec5 (new test)
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
        Thread.sleep(1000);
        contractorsmanagment.DeleteTheContractorsManagment();
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }

}
