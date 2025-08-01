package com.cts.selenium.t03_filereading;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class C09_ReadingFile_Upcasting {
    public static void main(String[] args) throws InterruptedException {
        try( FileInputStream fs =new FileInputStream("testdata/config.properties")){
            Properties p=new Properties();
            p.load(fs);
            String bname=p.getProperty("browsername");
            String url=p.getProperty("url");
            WebDriver driver=null;
            if(bname.equalsIgnoreCase("chrome")){
                driver=new ChromeDriver();

            }
            else if(bname.equalsIgnoreCase("edge")){
                driver=new EdgeDriver();

            }
            driver.get(url);
            Thread.sleep(5000);
            driver.close();

        }
        catch(IOException e){

        }
    }
}
