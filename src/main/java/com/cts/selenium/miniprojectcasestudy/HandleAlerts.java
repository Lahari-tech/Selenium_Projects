package com.cts.selenium.miniprojectcasestudy;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.time.Duration;

public class HandleAlerts {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void init() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("http://demo.automationtesting.in/Alerts.html");
    }

    @Test(priority = 1)
    public void test() {
        try {
            WebElement switchToMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'SwitchTo')]")));
            new Actions(driver).moveToElement(switchToMenu).perform();

            WebElement alertsOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Alerts')]")));
            alertsOption.click();
        } catch (Exception e) {
            System.out.println("Error in test(): " + e.getMessage());
        }
    }

    @Test(priority = 2)
    public void handleAlertWithOK() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Alert with OK')]"))).click();
            WebElement alertButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='OKTab']//button")));
            alertButton.click();
            Thread.sleep(2000);
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Alert with OK text: " + alert.getText());
            alert.accept();
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("Error in handleAlertWithOK(): " + e.getMessage());
        }
    }

    @Test(priority = 3)
    public void handleAlertWithOKCancel() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Alert with OK & Cancel')]"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'display a confirm box')]"))).click();
            Thread.sleep(2000);
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Confirm box text: " + alert.getText());
            alert.dismiss();
            Thread.sleep(2000);
            String confirmMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("demo"))).getText();
            System.out.println("Confirm Result: " + confirmMsg);
        } catch (Exception e) {
            System.out.println("Error in handleAlertWithOKCancel(): " + e.getMessage());
        }
    }

    @Test(priority = 4)
    public void handleAlertWithTextbox() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Alert with Textbox')]"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'demonstrate the prompt box')]"))).click();
            Thread.sleep(2000);
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            alert.sendKeys("Lahari");
            alert.accept();
            Thread.sleep(2000);
            String promptMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("demo1"))).getText();
            System.out.println("Prompt Result: " + promptMsg);
        } catch (Exception e) {
            System.out.println("Error in handleAlertWithTextbox(): " + e.getMessage());
        }
    }

    @AfterClass
    public void quit() {
        driver.quit();
    }
}
