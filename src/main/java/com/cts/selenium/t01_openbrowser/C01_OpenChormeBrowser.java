package com.cts.selenium.t01_openbrowser;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class C01_OpenChormeBrowser {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver cd=new ChromeDriver();
        Thread.sleep(5000);
        cd.close();
        EdgeDriver ed=new EdgeDriver();
        Thread.sleep(5000);
        ed.close();
        FirefoxDriver fd=new FirefoxDriver();
        Thread.sleep(5000);
        fd.close();



        /*ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless", "--disable-gpu", "--window-size=1920,1080");

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        System.out.println(driver.getTitle());
        driver.quit();*/






    }
}
