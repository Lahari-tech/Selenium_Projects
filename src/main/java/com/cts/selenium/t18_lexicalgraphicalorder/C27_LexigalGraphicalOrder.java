package com.cts.selenium.t18_lexicalgraphicalorder;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class C27_LexigalGraphicalOrder {
    @BeforeMethod
    public void m(){
        System.out.println("Step-1 - Open Browser");
        System.out.println("STEP 2 - Maximize");
        System.out.println("Step-3 - Implicitly Wait");
    }
    @Test
    public void test1(){
        System.out.println("Actual Test 1");
    }
    @Test
    public void test2(){
        System.out.println("Actual Test 2");
    }
    @AfterMethod
    public void closure(){
        System.out.println("Close Browser");
    }

}
