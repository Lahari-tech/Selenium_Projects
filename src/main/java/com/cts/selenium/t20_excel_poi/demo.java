package com.cts.selenium.t20_excel_poi;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class demo {
    WebDriver driver= null;
    @BeforeMethod
    public void init() throws InterruptedException {
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--disable-notifications");
        chromeOptions.addArguments("--disable-blink-features=AutomationControlled");
        chromeOptions.setExperimentalOption("excludeSwitches", new String[] { "enable-automation" });
        driver = new ChromeDriver(chromeOptions);
        driver.get("https://www.makemytrip.com/");
        driver.manage().window().maximize();
        Thread.sleep(7000);
    }
    @Test
    public void testcase1() throws InterruptedException {
        WebElement popclose = driver.findElement(By.className("commonModal__close"));
        popclose.click();
        Thread.sleep(5000);
        System.out.println(driver.getTitle());
        WebElement selcab = driver.findElement(By.xpath("//span[@class='chNavIcon appendBottom2 chSprite chCabs inactive']"));
        selcab.click();
        Thread.sleep(7000);
        System.out.println(driver.getTitle());
        // Click on the 'From' city input to activate it
        WebElement from = driver.findElement(By.id("fromCity"));
        from.click();

// Locate the actual input field for typing the city name
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement type = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='text'][@title='From']")));

// Use Actions class to send keys to the input field
        Actions actions = new Actions(driver);
        actions.moveToElement(type).sendKeys("Delhi").perform();




        WebElement searchDelhi = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[text()='Delhi cantt railway Junction, Kirby Place, Delhi Cantonment, New Delhi, Delhi, India']")
        ));
        searchDelhi.click();
        Thread.sleep(5000);
        WebElement searchManali = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@type='text' and @title='To']")
        ));
        searchManali.sendKeys("Manali");
        Thread.sleep(5000);
        driver.findElement(By.xpath("//span[text()='Manali, Himachal Pradesh, India']")).click();
        driver.findElement(By.xpath("//span[text()='Departure']")).click();
        while (true) {
            WebElement monthYearLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.className("DayPicker-Caption") // Adjust if needed
            ));
            String labelText = monthYearLabel.getText(); // e.g., "December 2025"

            if (labelText.contains("December") && labelText.contains("2025")) {
                break;
            }
            WebElement nextButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[contains(@class,'DayPicker-NavButton--next')]")
            ));
            nextButton.click();
        }
        WebElement targetDate = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@aria-label='Tue Dec 23 2025']") // Adjust if needed
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", targetDate);
        Actions a1 = new Actions(driver);
        WebElement ee = driver.findElement(By.xpath("(//span[@class='downArrow cswInputLabel'])[3]"));
        a1.click(ee).perform();
        WebElement hourElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//span[contains(text(),'06  Hr')]")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", hourElement);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", hourElement);
        WebElement minuteElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//span[contains(text(),'30  min')]")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", minuteElement);
        WebElement amElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//span[text()='AM']")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", amElement);

        WebElement Element = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//span[text()='APPLY']")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", Element);

        driver.findElement(By.xpath("//a[text()='Search']")).click();
        Thread.sleep(5000);
        try {
            WebElement closePopup = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt='Close']")));
            closePopup.click();
        } catch (Exception e) {
            System.out.println("Popup not found or already closed.");
        }
        // Select the SUV option
        WebElement SUVSelect = driver.findElement(By.xpath("//span[text()='SUV']"));
        SUVSelect.click();
        Thread.sleep(1000); // Ideally, use WebDriverWait for better reliability
        List<WebElement> priceElements = driver.findElements(By.xpath("//span[@class='cabDetailsCard_price__SHN6W']"));
        List<Double> cabCharges = new ArrayList<>();
        for (WebElement priceElement : priceElements) {
            String priceText = priceElement.getText().replace("₹", "").replace(",", "").trim();
            try {
                double price = Double.parseDouble(priceText);
                cabCharges.add(price);
            } catch (NumberFormatException e) {
                System.out.println("Invalid price format: " + priceText);
            }
        }
        Collections.sort(cabCharges);
        System.out.println("Three lowest cab charges:");
        for (int i = 0; i < Math.min(3, cabCharges.size()); i++) {
            System.out.println("₹" + cabCharges.get(i));
        }
        WebElement moreEle = driver.findElement(By.xpath("(//span[text()='More'])[1]"));
        Actions x=new Actions(driver);
        x.moveToElement(moreEle).perform();
        WebElement giftcard = driver.findElement(By.xpath("//a[text()='Giftcards']"));
        giftcard.click();
        Thread.sleep(5000);
        System.out.println(driver.getTitle());
        Actions a = new Actions(driver);
        a.scrollByAmount(0,300).perform();
        WebElement wedgiftcard = driver.findElement(By.xpath("//h3[text()='Wedding Gift Card']"));
        wedgiftcard.click();
        Thread.sleep(5000);
        System.out.println(driver.getTitle());
        Actions b = new Actions(driver);
        b.scrollByAmount(0,1000).perform();
        WebElement sendname= driver.findElement(By.xpath("//input[@name='senderName']"));
        sendname.click();
        sendname.sendKeys("lorry");
        WebElement sendmobno= driver.findElement(By.xpath("//input[@name='senderMobileNo']"));
        sendmobno.click();
        sendmobno.sendKeys("1234567890");
        WebElement sendemail = driver.findElement(By.xpath("//input[@name='senderEmailId']"));
        sendemail.click();
        sendemail.sendKeys("abc@cbc");
        WebElement buynow = driver.findElement(By.xpath("//button[text()='BUY NOW']"));
        buynow.click();
        Thread.sleep(5000);
        WebElement display1= driver.findElement(By.xpath("//p[text()='Please fill in the required information below.']"));
        String errormsg1= display1.getText();
        System.out.println(errormsg1);
        WebElement display2= driver.findElement(By.xpath("//p[text()='Please enter a valid Email id.']"));
        String errormsg2 =display2.getText();
        System.out.println(errormsg2);
        WebElement hotelsTab = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Hotels']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", hotelsTab);
        WebElement ret = driver.findElement(By.xpath("//span[text()='Hotels']"));
        System.out.println(ret.getText());
        Thread.sleep(3000);
        WebElement guestDropdown = driver.findElement(By.xpath("//input[@id='guest']"));
        guestDropdown.click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[@data-testid='adult_count']")).click();
        List<WebElement> adultOptions = driver.findElements(By.xpath("//ul[@class='gstSlct__list']/li"));
        List<Integer> adultCounts = new ArrayList<>();

        for (WebElement option : adultOptions) {
            String text = option.getText().trim();
            try {
                adultCounts.add(Integer.parseInt(text));
            } catch (NumberFormatException e) {
                System.out.println("Skipping non-numeric option: " + text);
            }
        }
        System.out.println("Adult count options: " + adultCounts);
    }
    @AfterMethod
    public void last() throws InterruptedException {
        Thread.sleep(7000);
        driver.close();
    }
}
