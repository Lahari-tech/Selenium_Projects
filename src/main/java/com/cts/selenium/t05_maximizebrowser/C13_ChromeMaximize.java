package com.cts.selenium.t05_maximizebrowser;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class C13_ChromeMaximize {
    @Test
    public void maxBrowser() throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        WebDriver.Options op=driver.manage();
        WebDriver.Window w=op.window();
        w.maximize();
        Thread.sleep(5000);
        driver.close();
    }
    @Test
    public void minBrowser() throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        WebDriver.Options op=driver.manage();
        WebDriver.Window w=op.window();
        w.minimize();
        Thread.sleep(5000);
        driver.close();
    }
    @Test
    public void resizeBrowser() throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        WebDriver.Options op=driver.manage();
        WebDriver.Window w=op.window();
        Dimension d=new Dimension(500,500);
        w.setSize(d);
        Thread.sleep(5000);
        driver.close();
    }
}
