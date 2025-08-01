package com.cts.selenium.t14_switchtoalerts;

import com.cts.selenium.utils.CommonUtil;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class C24_Alerts {
    WebDriver driver = null;

    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
        driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_confirm");
    }
    @Test
    public void testcase1(){
        driver.switchTo().frame(driver.findElement(By.id("iframeResult")));
        driver.findElement(By.xpath("//button[text()='Try it']")).click();

        Alert a=driver.switchTo().alert();
        String txt=a.getText();
        a.accept();
        //to dismiss
        //a.dismiss();

    }

    @AfterMethod
    public void endit(){
        CommonUtil.sureWait(1);
        driver.quit();
    }
}
