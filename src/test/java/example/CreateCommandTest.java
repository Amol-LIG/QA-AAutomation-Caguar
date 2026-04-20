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

public class CreateCommandTest {


//     WebDriver driver = new ChromeDriver();
//
//    public  WebDriver driver ;
    ////    public WebDriverWait wait;
//    ExtentReports extent;
//   ExtentTest test;




    protected WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://leader-fms.discretal.com");


    }

//
//    void launchBrowser() {
//        WebDriverManager.chromedriver().setup();
//
    ////
    ////        System.out.println("Chrome binary: " + System.getProperty("webdriver.chrome.driver"));
    ////
    ////
    ////        // Set Chrome options for headless mode
    ////        ChromeOptions options = new ChromeOptions();
    ////        options.addArguments("--headless");
    ////        options.addArguments("--disable-gpu"); // Disable GPU hardware acceleration
    ////        options.addArguments("--disable-dev-shm-usage"); // Overcome limited resource problems
    ////        options.addArguments("--no-sandbox"); // Bypass OS security model
    ////
    ////
    ////
    ////        // Initialize driver with Chrome options
    ////        driver = new ChromeDriver(options);
    ////
//
//
//        driver.manage().window().maximize();
//        driver.get("https://leader-fms.discretal.com");
//
//
//    }

//
//    @BeforeMethod
//    public void setup() {
//        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("extentReport.html");
//        extent = new ExtentReports();
//        extent.attachReporter(sparkReporter);
//
//        test = extent.createTest("LoginTest", "Verifying login functionality");
//        launchBrowser();
//    }


    @Test
    public void ClickOnTheCommandTest() throws IOException, InterruptedException
    {
        CreateCommand createCommand=new CreateCommand(driver);
        createCommand.enterUsername("Admin");
        createCommand.enterPassword("Leader@123");
        createCommand.clickLogin();
        Thread.sleep(2000);
        createCommand.clickOnSetting();


        Thread.sleep(1000);

        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(13) > a"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);

    }

    @Test
    public void ClickCreateTheCommandTest() throws IOException, InterruptedException {
        CreateCommand createCommand = new CreateCommand(driver);
        createCommand.enterUsername("Admin");
        createCommand.enterPassword("Leader@123");
        createCommand.clickLogin();
        Thread.sleep(2000);
        createCommand.clickOnSetting();

        Thread.sleep(1000);

        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(13) > a"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
        Thread.sleep(1000);
        createCommand.clickOnTheCreateCommand();
        Thread.sleep(2000);
        createCommand.EnterTheDescriptionInCommand("Testing");
        Thread.sleep(1000);
        createCommand.ClickOnTheTypeInCommand();
        Thread.sleep(1000);
        createCommand.SelectOnTheTypeInCommand();
        Thread.sleep(1000);
        createCommand.ClickOnTheSaveInCreateCommand();

    }
    @Test
    public void ClickOnTheDeleteCommandTest() throws IOException, InterruptedException {
        CreateCommand createCommand = new CreateCommand(driver);
        createCommand.enterUsername("Admin");
        createCommand.enterPassword("Leader@123");
        createCommand.clickLogin();
        Thread.sleep(2000);
        createCommand.clickOnSetting();

        Thread.sleep(1000);

        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(13) > a"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
        Thread.sleep(1000);
createCommand.ClickOnTheDeleteCommand();
        Thread.sleep(1000);
        //createCommand.ClickOnTheRemoveCommand();
    }
    @Test
    public void ClickOnTheEditCommandTest() throws IOException, InterruptedException {
        CreateCommand createCommand = new CreateCommand(driver);
        createCommand.enterUsername("Admin");
        createCommand.enterPassword("Leader@123");
        createCommand.clickLogin();
        Thread.sleep(2000);
        createCommand.clickOnSetting();

        Thread.sleep(1000);

        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(13) > a"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
        Thread.sleep(1000);
        createCommand.ClickOnTheEditCommand();
        Thread.sleep(1000);
        createCommand.ClearEnterTheDescriptionInCommand();
        Thread.sleep(1000);
        createCommand.EnterTheDescriptionInCommand("engion repai");
        Thread.sleep(1000);
        createCommand.ClickOnTheSaveInCreateCommand();
    }
    @Test
    public void ClickSearchTheCommandTest() throws IOException, InterruptedException {
        CreateCommand createCommand = new CreateCommand(driver);
        createCommand.enterUsername("Admin");
        createCommand.enterPassword("Leader@123");
        createCommand.clickLogin();
        Thread.sleep(2000);
        createCommand.clickOnSetting();

        Thread.sleep(1000);

        WebElement hiddenElement = driver.findElement(By.cssSelector("#sideMenu > div > ul:nth-child(3) > div:nth-child(13) > a"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);
        Thread.sleep(1000);
        createCommand.SearchTheTypeInCommand("Testing");
    }






    @AfterMethod
    public void teardown() {
        driver.quit();
    }

}






