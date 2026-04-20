package org.example.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CreateCommand {


    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.name("email");
    private By passwordField = By.name("password");
    private By Login = By.xpath("//*[@id=\"root\"]/div/main/div[2]/form/div/div[2]/button[2]");
    private By ClickOnSetting =By.xpath("(//button[@class='MuiButtonBase-root MuiBottomNavigationAction-root css-oeumz8'])[2]");
    private By ClickRefreshToken =By.xpath("//button[@class='MuiButtonBase-root MuiIconButton-root MuiIconButton-edgeEnd MuiIconButton-sizeSmall css-2n4y0m']");
    private By ClickCommand =By.xpath("(//a[contains(@class,'MuiListItemButton-root')])[2]");
private By ClickCreateCommand=By.xpath("//button[@aria-label='Create commands']//*[name()='svg']");
private By EnterDescriptionInCreateCommand=By.xpath("/html/body/div/div/div/div[2]/div/div[1]/div[2]/div/div/div/div/div[1]/div/input");
private By ClickTypeCreateCommand=By.xpath("(//div[@role='combobox'])[1]");
private By SelectTypeCreateCommand=By.xpath("(//li[normalize-space()='Engine Resume'])[1]");
private By ClickSaveCreateCommand=By.xpath("//*[@id=\"root\"]/div/div/div[2]/div/div[2]/button[2]");
private By SearchCommand=By.xpath("/html/body/div/div/div/div[2]/div/div/div/div/input");
private By ClickEditCommand=By.xpath("//*[@id=\"1\"]/td[4]/div/button[1]");
private By ClickDeleteCommand=By.xpath("//*[@id=\"1\"]/td[4]/div/button[2]");
private By ClickRemove=By.xpath("//*[@id=\"1\"]/td[4]/div[2]/div/div[2]/button");





    // Constructor to initialize driver
    public CreateCommand(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterUsername(String username) {
        WebElement userField = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
        userField.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement passField = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        passField.sendKeys(password);
    }

//    public void enterthecaptcha(String captcha) {
//        WebElement ENTERCAPTCHA = wait.until(ExpectedConditions.visibilityOfElementLocated(Captcha));
//        ENTERCAPTCHA.sendKeys(captcha);
//    }

    public void clickLogin() {
        WebElement loginclick = wait.until(ExpectedConditions.visibilityOfElementLocated(Login));
        loginclick.click();
    }

    public void clickOnSetting() {
        WebElement CLICKSETTING = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnSetting));
        CLICKSETTING.click();
    }
    public void clickOnTheCommand()
    {
        WebElement CLICKCREATECOMMAND= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCommand));
        CLICKCREATECOMMAND.click();
    }
    public void clickOnTheCreateCommand()
    {
        WebElement CLICKCREATECOMMAND= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCreateCommand));
        CLICKCREATECOMMAND.click();
    }
    public void EnterTheDescriptionInCommand(String EnertDesCommand)
    {
        WebElement ENTERDESCRIPTIONCOMMAND= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterDescriptionInCreateCommand));
        ENTERDESCRIPTIONCOMMAND.sendKeys(EnertDesCommand);
    }
    public void ClearEnterTheDescriptionInCommand()
    {
        WebElement ENTERDESCRIPTIONCOMMAND= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterDescriptionInCreateCommand));
        ENTERDESCRIPTIONCOMMAND.clear();
    }
    public void ClickOnTheTypeInCommand()
    {
        WebElement CLICKTYPECOMMAND= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickTypeCreateCommand));
        CLICKTYPECOMMAND.click();
    }
    public void SelectOnTheTypeInCommand()
    {
        WebElement SELECTTYPECOMMAND= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTypeCreateCommand));
        SELECTTYPECOMMAND.click();
    }
    public void ClickOnTheSaveInCreateCommand()
    {
        WebElement SAVECREATECOMMAND= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSaveCreateCommand));
        SAVECREATECOMMAND.click();
    }
    public void SearchTheTypeInCommand(String SearchTheCommand)
    {
        WebElement SEARCHCOMMAND= wait.until(ExpectedConditions.visibilityOfElementLocated(SearchCommand));
        SEARCHCOMMAND.sendKeys(SearchTheCommand);
    }
    public void ClickOnTheEditCommand()
    {
        WebElement EDITCOMMAND= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditCommand));
        EDITCOMMAND.click();
    }
    public void ClickOnTheDeleteCommand()
    {
        WebElement DELETECOMMAND= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeleteCommand));
        DELETECOMMAND.click();
    }
    public void ClickOnTheRemoveCommand()
    {
        WebElement REMOVECOMMAND= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRemove));
        REMOVECOMMAND.click();
    }























}
