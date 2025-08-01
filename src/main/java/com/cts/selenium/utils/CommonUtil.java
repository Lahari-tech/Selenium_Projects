package com.cts.selenium.utils;

public class CommonUtil {
    public static void sureWait(int seconds){
        try{
            Thread.sleep(seconds*1000L);
        }
        catch(InterruptedException e){
            throw new RuntimeException(e);
        }
    }
}
