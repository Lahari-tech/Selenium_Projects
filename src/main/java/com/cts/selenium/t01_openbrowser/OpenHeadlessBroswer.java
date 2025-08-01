package com.cts.selenium.t01_openbrowser;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class OpenHeadlessBroswer{
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Open Browser");
        ChromeOptions co =new ChromeOptions();
        co.addArguments("--headless=new");
        ChromeDriver cd=new ChromeDriver(co);
        Thread.sleep(5000);
        cd.close();
        System.out.println("Headline Browser Closed");


    }
}
