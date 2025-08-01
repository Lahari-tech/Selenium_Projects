package com.cts.selenium.t06_locateelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import java.time.Duration;

public class C15_LocateElement {
    @Test
    public void LocateEle() throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        //The below line part of code is used to make the execution of the code to wait for the
        //given time interval.
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
        driver.get("https://webapps.tekstac.com/SeleniumApp2/Pandemic/Pandemic.html");
        By submit_button_id = By.id("VirusTest");
        WebElement submit_ele = driver.findElement(submit_button_id);
        //WebElement submit_button = driver.findElement(By.id("VirusTest"));
        //submit_button.click();
        submit_ele.click();
        Thread.sleep(5000);
        driver.close();

    }
    @Test
    public void LocateEleAboveAge() throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        //The below line part of code is used to make the execution of the code to wait for the
        //given time interval.
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
        driver.get("https://webapps.tekstac.com/SeleniumApp2/Pandemic/Pandemic.html");
        By above60ageId = By.xpath("//input[@id='aboveyes']");
        WebElement radio_ele = driver.findElement(above60ageId);
        radio_ele.click();
        Thread.sleep(5000);
        driver.close();

    }

}
