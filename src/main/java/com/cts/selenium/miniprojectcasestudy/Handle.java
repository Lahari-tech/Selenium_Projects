package com.cts.selenium.miniprojectcasestudy;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import java.time.Duration;

public class Handle {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("http://demo.automationtesting.in/Alerts.html");
    }

    @Test
    public void handleAllAlerts() {
        try {
            // Alert with OK
            driver.findElement(By.xpath("//a[contains(text(),'Alert with OK')]")).click();
            driver.findElement(By.id("OKTab")).click();
            Alert alert = driver.switchTo().alert();
            System.out.println("Alert with OK text: " + alert.getText());
            alert.accept();

            // Alert with OK & Cancel
            driver.findElement(By.xpath("//a[contains(text(),'Alert with OK & Cancel')]")).click();
            driver.findElement(By.xpath("//button[contains(text(),'display a confirm box')]")).click();
            alert = driver.switchTo().alert();
            System.out.println("Confirm box text: " + alert.getText());
            alert.dismiss();
            String confirmMsg = driver.findElement(By.id("demo")).getText();
            System.out.println("Confirm Result: " + confirmMsg);

            // Alert with Textbox (Prompt)
            driver.findElement(By.xpath("//a[contains(text(),'Alert with Textbox')]")).click();
            driver.findElement(By.xpath("//button[contains(text(),'demonstrate the prompt box')]")).click();
            alert = driver.switchTo().alert();
            alert.sendKeys("YourName"); // Replace with actual name if needed
            alert.accept();
            String promptMsg = driver.findElement(By.id("demo1")).getText();
            System.out.println("Prompt Result: " + promptMsg);

        } catch (Exception e) {
            System.out.println("Something went wrong: " + e.getMessage());
        }
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}

