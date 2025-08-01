package com.cts.selenium.t04_FileReadingSeparateClasses;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesFileReader {
    static String ans=null;
    public static String getProperty(String filename, String key){
        try(FileInputStream fis= new FileInputStream("testdata/"+filename+".properties")){
            Properties p=new Properties();
            p.load(fis);
            ans=p.getProperty(key);

        }
        catch(IOException e){

        }
        return ans;
    }
}
