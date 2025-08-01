package com.cts.selenium.t02_openurl;

import org.openqa.selenium.chrome.ChromeDriver;

public class C04_OpenUrl {
    public static void main(String[] args) {
        ChromeDriver cd = new ChromeDriver();
        cd.get("https://onecognizant.cognizant.com");
    }
}
