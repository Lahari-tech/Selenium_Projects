package com.cts.selenium.t06_locateelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class C16_LocateElementBesforeMethod {
    WebDriver driver=null;
    //@BeforeMethod
    @BeforeClass
    public void  init(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
        driver.get("https://webapps.tekstac.com/SeleniumApp2/Pandemic/Pandemic.html");

    }
    @Test
    public void radioButton(){
        WebElement yesButton = driver.findElement(By.xpath("//input[@id='aboveyes']"));
        yesButton.click();
    }
    @Test
    public void submitButton(){
        WebElement submitBut = driver.findElement(By.xpath("//input[@id='VirusTest']"));
        submitBut.click();
    }
}
