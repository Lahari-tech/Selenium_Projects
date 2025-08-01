package com.cts.selenium.t01_openbrowser;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class C02_OpenBrowser {
    public static void main(String[] args) throws InterruptedException {
        EdgeDriver ed=new EdgeDriver();
        Thread.sleep(5000);
        ed.close();
        FirefoxDriver fd=new FirefoxDriver();
        Thread.sleep(5000);
        fd.close();
    }
}
