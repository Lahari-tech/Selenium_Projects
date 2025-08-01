package com.cts.selenium.t12_switchtowindows;

import com.cts.selenium.utils.CommonUtil;
/*
            if(pr.equals(amount2)){
                System.out.println("matching");
            }

            else{
                System.out.println("not matching");
            }
This if-else is used with Java to do in Selenium we use Assert
*/




import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class C22_Requirement {

    WebDriver driver = null;

    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
        driver.get("https://webapps.tekstac.com/PurchaseApp/");
    }

    @Test
    public void switchtab(){

        WebElement we = driver.findElement(By.xpath("//tr[2]/td[3]"));
        String n = we.getText();
        System.out.println(n);

        WebElement ws = driver.findElement(By.linkText("Computer"));
        ws.click();

        Set<String> allwindows = driver.getWindowHandles();
        System.out.println(allwindows.size());
        List<String> windowsall = new ArrayList<>(allwindows);
        System.out.println(driver.getTitle());//Main Page Title
        driver.switchTo().window(windowsall.get(1));
        System.out.println(driver.getTitle()); //New Page Title

        WebElement waa = driver.findElement(By.xpath("//h2"));
        String amount1 = waa.getText();
        String amount2 = amount1.split(" ")[1].replaceAll(",","");
        System.out.println(amount2);

        //This will not print anything boolean values if it fails we get exception
        Assert.assertEquals(n,amount2,"Amount is not matching");

        driver.close();
        driver.switchTo().window(windowsall.get(0));
        System.out.println(driver.getTitle());
    }

    @AfterMethod
    public void endit(){
        CommonUtil.sureWait(10);
        driver.close();
    }

}
