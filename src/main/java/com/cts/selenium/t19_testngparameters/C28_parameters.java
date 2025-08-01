package com.cts.selenium.t19_testngparameters;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class C28_parameters {
    @Parameters({"url","bn"})
    @BeforeMethod
    public void start(String appurl, String browserName){
        System.out.println("Open chrome"+browserName);
        System.out.println("Maximize");
        System.out.println("wait");
        System.out.println("Open url"+appurl);;
    }
    @Test
    public void test1(){
        System.out.println("Browser");
    }
    @AfterMethod
    public void closure(){
        System.out.println("Close Browser");
    }
}
