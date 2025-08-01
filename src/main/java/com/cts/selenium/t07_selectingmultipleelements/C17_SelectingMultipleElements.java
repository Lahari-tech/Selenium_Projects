package com.cts.selenium.t07_selectingmultipleelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
//Dynamic X-Path for rows
public class C17_SelectingMultipleElements {
    WebDriver driver=null;
    @BeforeMethod
    public void init(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://webapps.tekstac.com/RentaCar/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));

    }
    @Test
    public void selectingmultiple(){
        List<WebElement> allelements = driver.findElements(By.xpath("//tr"));
        System.out.println(allelements.size());
        for(int i=1; i<= allelements.size(); i++){
            WebElement eachRowElement =driver.findElement(By.xpath("//tr["+i+"]/td[1]"));
            String fieldName = eachRowElement.getText();
            System.out.println("Field name: "+fieldName);
        }
    }
    @Test
    public void selectdropdown(){
        List<WebElement> allElements1= driver.findElements(By.xpath("//tr[5]/td[2]/select[@id='cartype']/option"));
        System.out.println(allElements1.size());
        String car_type="SUV";
        for(int i=1; i<= allElements1.size(); i++){
            WebElement eachCarType=driver.findElement(By.xpath("//tr[5]/td[2]/select[@id='cartype']/option[ "+i+"]"));
            String fieldName1= eachCarType.getText();
            if(fieldName1.equalsIgnoreCase(car_type)){
                eachCarType.click();
            }
        }
    }
    @AfterMethod
    public void closebrowser() throws InterruptedException {
        Thread.sleep(5000);
        driver.close();
    }
}
