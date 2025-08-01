package com.cts.selenium.t04_FileReadingSeparateClasses;

import org.openqa.selenium.WebDriver;

public class C12_Text {
    public static void main(String[] args) {
        String bname=PropertiesFileReader.getProperty("config","browsername");
        String url=PropertiesFileReader.getProperty("config","url");
        WebDriver driver=C11_BrowserFactory.getBrowser(bname);
        driver.get(url);
    }
}
