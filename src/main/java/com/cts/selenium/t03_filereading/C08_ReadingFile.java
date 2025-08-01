package com.cts.selenium.t03_filereading;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class C08_ReadingFile {
    public static void main(String[] args) throws InterruptedException {
       try( FileInputStream fs =new FileInputStream("testdata/config.properties")){
           Properties p=new Properties();
           p.load(fs);
           String bname=p.getProperty("browsername");
           String url=p.getProperty("url");
           if(bname.equalsIgnoreCase("chrome")){
               ChromeDriver cd=new ChromeDriver();
               cd.get(url);
               Thread.sleep(5000);
               cd.close();
           }
           else if(bname.equalsIgnoreCase("edge")){
               EdgeDriver ed=new EdgeDriver();
               ed.get(url);
               Thread.sleep(5000);
               ed.close();
           }
       }
       catch(IOException e){

       }

    }
}
