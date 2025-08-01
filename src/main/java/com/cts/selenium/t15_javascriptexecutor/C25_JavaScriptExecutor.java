package com.cts.selenium.t15_javascriptexecutor;

import com.cts.selenium.utils.CommonUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class C25_JavaScriptExecutor {
    WebDriver driver = null;

    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
        driver.get("https://webapps.tekstac.com/selenium/LOGIN_WEBPAGE/index.html");
    }
    @Test
    public void testcase1(){
        WebElement emailEle = driver.findElement(By.id("email"));
        WebElement passEle = driver.findElement(By.id("pass"));
        WebElement loginEle = driver.findElement(By.xpath("//input[@value='Login']"));

        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("arguments[0].value='abc@gmail.com'",emailEle);
        js.executeScript("arguments[0].value='1233456'",passEle);

        //ALL IN ONE LINE
        js.executeScript("arguments[0].value='abc@gmail.com'; arguments[1].value='123456';arguments[2].click();",emailEle,passEle,loginEle);

    }

    @AfterMethod
    public void endit(){
        CommonUtil.sureWait(1);
        driver.quit();

    }
}
