package com.cts.selenium.t02_openurl;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C07_OpenUrlUsingNavigation_back_forward {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver cd=new ChromeDriver();
        WebDriver.Navigation n=cd.navigate();
        n.to("https://onecognizant.cognizant.com");
        Thread.sleep(5000);

        n.to("https://cognizant.tekstac.com");
        Thread.sleep(8000);
        n.back();
        Thread.sleep(8000);
        n.forward();
        Thread.sleep(8000);
        cd.close();

    }
}
