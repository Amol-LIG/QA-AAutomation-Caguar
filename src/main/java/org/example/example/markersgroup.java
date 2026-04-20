package org.example.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class markersgroup {


    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.name("email");
    private By passwordField = By.name("password");
    private By Login = By.xpath("//*[@id=\"root\"]/div/main/div[2]/form/div/div[2]/button[2]");
    private By ClickOnSetting =By.xpath("(//button[@class='MuiButtonBase-root MuiBottomNavigationAction-root css-oeumz8'])[2]");
    private By ClickMarkersgroup=By.xpath("//*[@id=\"sideMenu\"]/div/ul[1]/div[8]/a");
private By CreateMarkersGroup =By.xpath("//*[@id=\"root\"]/div/div/div[2]/button");
private By EnterName =By.xpath("//input[@class='MuiInputBase-input MuiOutlinedInput-input MuiInputBase-inputSizeSmall css-o4qvae']");
    private By ClickSave =By.xpath("//button[text()='Save']");
private By Search =By.xpath("//input[@class='MuiInputBase-input MuiOutlinedInput-input MuiInputBase-inputSizeSmall css-o4qvae']");
private By ClickEdit =By.xpath("(//button[@type='button'])[6]");
private By Delete =By.xpath("(//button[@type='button'])[7]");
    private By ClickRemove =By.xpath("//button[text()='Remove']");
private By ClickContainerInMarkersgroup =By.xpath("(//div[@class='MuiAccordionSummary-content MuiAccordionSummary-contentGutters css-l0jafl'])[1]");
private By ClickSelectContainerInMarkersGroup =By.xpath("(//button[normalize-space()='Select Markers'])[1]");
private By SelectMarkerInMarkersGroup =By.xpath("//*[@id=\"1\"]/td[1]/span");
private By SaveMarkerInMarkersGroup =By.xpath("(//button[@class='MuiButtonBase-root MuiButton-root MuiButton-contained MuiButton-containedPrimary MuiButton-sizeMedium MuiButton-containedSizeMedium MuiButton-colorPrimary MuiButton-root MuiButton-contained MuiButton-containedPrimary MuiButton-sizeMedium MuiButton-containedSizeMedium MuiButton-colorPrimary float-right css-1u2neql'])[1]");


    // Constructor to initialize driver
    public markersgroup(WebDriver driver) {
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
    public void clickOnMarkersgroup()
    {
        WebElement CLICKCONTAINERGROUP= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickMarkersgroup));
        CLICKCONTAINERGROUP.click();
    }

    public void ClickOnCreateMarkersrgroup()
    {
        WebElement CLICKCREATE= wait.until(ExpectedConditions.visibilityOfElementLocated(CreateMarkersGroup));
        CLICKCREATE.click();
    }

    public void EnterTheName(String TheName)
    {
        WebElement ENTERNAMES= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterName));
        ENTERNAMES.sendKeys(TheName);
    }


    public void ClickOnTheSave()
    {
        WebElement CLICKSAVE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSave));
        CLICKSAVE.click();
    }


    public void SearchTheContainerGroup(String TheGroup)
    {
        WebElement THEGROUP= wait.until(ExpectedConditions.visibilityOfElementLocated(Search));
        THEGROUP.sendKeys(TheGroup);
    }

    public void ClickOnTheEdit()
    {
        WebElement CLICKEDIT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEdit));
        CLICKEDIT.click();
    }
    public void ClickOnTheDelete()
    {
        WebElement CLICKDELETE= wait.until(ExpectedConditions.visibilityOfElementLocated(Delete));
        CLICKDELETE.click();
    }
    public void ClickOnTheContainerinMarkersgroup()
    {
        WebElement CLICKCONTAINEINCONATAINERGROUP= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickContainerInMarkersgroup));
        CLICKCONTAINEINCONATAINERGROUP.click();
    }
    public void ClickSelectOnTheContainerinMarkersgroup()
    {
        WebElement CLICKSELECTCONTAINEINCONATAINERGROUP= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectContainerInMarkersGroup));
        CLICKSELECTCONTAINEINCONATAINERGROUP.click();
    }
    public void SelectMarkerinMarkersgroup()
    {
        WebElement SELECTMAKERINEINCONATAINERGROUP= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectMarkerInMarkersGroup));
        SELECTMAKERINEINCONATAINERGROUP.click();
    }
    public void SaveSelectMarkerinMarkersgroup()
    {
        WebElement SAVESELECTMAKERINEINCONATAINERGROUP= wait.until(ExpectedConditions.visibilityOfElementLocated(SaveMarkerInMarkersGroup));
        SAVESELECTMAKERINEINCONATAINERGROUP.click();
    }

    public void ClickOnTheRemove()
    {
        WebElement REMOVE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRemove));
        REMOVE.click();
    }










}
