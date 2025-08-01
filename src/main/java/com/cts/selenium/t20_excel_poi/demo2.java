package com.cts.selenium.t20_excel_poi;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class demo2 {
    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test(priority = 1)
    public void testCabBookingLowestCharges() throws InterruptedException {
        driver.get("https://www.makemytrip.com/cab/");

        // Switch to frame or close login modal if required
        Thread.sleep(3000);

        driver.findElement(By.xpath("//label[text()='One Way']")).click();

        WebElement fromCity = driver.findElement(By.id("fromCity"));
        fromCity.click();
        fromCity.sendKeys("Delhi");
        Thread.sleep(1000);
        fromCity.sendKeys(Keys.ENTER);

        WebElement toCity = driver.findElement(By.id("toCity"));
        toCity.click();
        toCity.sendKeys("Manali");
        Thread.sleep(1000);
        toCity.sendKeys(Keys.ENTER);

        WebElement departure = driver.findElement(By.id("departure"));
        departure.click();
        // Adjust date picker selector accordingly
        driver.findElement(By.xpath("//div[@aria-label='Mon Dec 23 2019']")).click();

        WebElement pickupTime = driver.findElement(By.id("pickupTime"));
        pickupTime.clear();
        pickupTime.sendKeys("06:30 AM");

        Select carType = new Select(driver.findElement(By.id("carType")));
        carType.selectByVisibleText("SUV");

        driver.findElement(By.id("searchBtn")).click();

        // Wait and fetch lowest price
        Thread.sleep(5000);
        WebElement priceElement = driver.findElement(By.xpath("//div[contains(@class,'lowest-price')]"));
        String priceText = priceElement.getText();
        System.out.println("Lowest SUV Price: " + priceText);
        Assert.assertNotNull(priceText);
    }

    @Test(priority = 2)
    public void testGiftCardInvalidEmail() throws InterruptedException {
        driver.get("https://www.makemytrip.com/gift-cards/");

        Thread.sleep(3000);
        driver.findElement(By.xpath("//h3[text()='Group Gifting']")).click();

        WebElement amountInput = driver.findElement(By.id("amount"));
        amountInput.sendKeys("500");

        WebElement emailInput = driver.findElement(By.id("email"));
        emailInput.sendKeys("invalid-email"); // invalid format

        driver.findElement(By.id("submitBtn")).click();

        WebElement errorMsg = driver.findElement(By.id("errorMsg"));
        String error = errorMsg.getText();
        System.out.println("Error Message: " + error);
        Assert.assertTrue(error.contains("invalid"));
    }

    @Test(priority = 3)
    public void testHotelAdultDropdown() throws InterruptedException {
        driver.get("https://www.makemytrip.com/hotels/");

        Thread.sleep(3000);
        WebElement roomsGuests = driver.findElement(By.id("guest"));
        roomsGuests.click();

        WebElement adultDropdown = driver.findElement(By.id("adult-dropdown"));
        Select select = new Select(adultDropdown);
        List<WebElement> options = select.getOptions();
        List<String> adultCounts = new ArrayList<>();

        for (WebElement option : options) {
            adultCounts.add(option.getText());
        }

        System.out.println("Adult Counts: " + adultCounts);
        Assert.assertFalse(adultCounts.isEmpty());
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
