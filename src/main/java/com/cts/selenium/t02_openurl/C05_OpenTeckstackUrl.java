package com.cts.selenium.t02_openurl;

import org.openqa.selenium.chrome.ChromeDriver;

public class C05_OpenTeckstackUrl {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver cd=new ChromeDriver();
        cd.get("https://onecognizant.cognizant.com");
        Thread.sleep(8000);
        cd.get("https://cognizant.tekstac.com");
        Thread.sleep(8000);

    }

}
