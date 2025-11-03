import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class swagLabs {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        System.setProperty("webdriver.chrome.driver", "src\\main\\resources\\chromedriver141.exe");

        // --- Chrome configuration ---
        ChromeOptions options = new ChromeOptions();

        // Run Chrome in guest mode to avoid Google account sync popups
        options.addArguments("--guest");

        // Disable Chrome password leak/breach detection
        options.addArguments("--disable-features=PasswordLeakDetection,PasswordCheck,AutofillServerCommunication");

        // Disable other intrusive popups
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");
        options.addArguments("--start-maximized");
        options.addArguments("--no-default-browser-check");
        options.addArguments("--no-first-run");
        options.addArguments("--disable-sync");

        // Preferences to turn off password manager
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        // Initialize WebDriver with these options
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);

    }

    @AfterMethod
    public void tearDown() {
        // Close browser after test
        //driver.quit();
    }

    @Test
    public void sauceDemoLogin() {

        // Open the site
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.cssSelector("#login-button")).click();

        Assert.assertEquals(driver.findElement(By.cssSelector(".title")).getText(),"Products");
        Assert.assertEquals(driver.getTitle(),"Swag Labs");
        Assert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/inventory.html");
    }

    @Test
    public void buyProduct(){

        // Open the site
        driver.get("https://www.saucedemo.com/");

        String item1 = "Sauce Labs Backpack";
        String item2 = "Sauce Labs Fleece Jacket";

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.cssSelector("#login-button")).click();

        driver.findElement(By.xpath("//div[text()='"+item1+"']/../../..//button")).click();
        driver.findElement(By.xpath("//div[text()='"+item2+"']/../../..//button")).click();

        String item1Name = driver.findElement(By.xpath("//div[text()='"+item1+"']")).getText();
        String item2Name = driver.findElement(By.xpath("//div[text()='"+item2+"']")).getText();
        String item1Price = driver.findElement(By.xpath("//div[text()='"+item1+"']/../../..//button/../div")).getText();
        String item2Price = driver.findElement(By.xpath("//div[text()='"+item2+"']/../../..//button/../div")).getText();

        driver.findElement(By.xpath("//div[@id=\"shopping_cart_container\"]")).click();

        String item1ActualName = driver.findElement(By.xpath("//div[text()='"+item1+"']")).getText();
        String item2ActualName = driver.findElement(By.xpath("//div[text()='"+item2+"']")).getText();
        String item1ActualPrice = driver.findElement(By.xpath("//div[text()='"+item1+"']/../../div[2]/div")).getText();
        String item2ActualPrice = driver.findElement(By.xpath("//div[text()='"+item2+"']/../../div[2]/div")).getText();

        Assert.assertEquals(item1ActualName,item1Name);
        Assert.assertEquals(item2ActualName,item2Name);
        Assert.assertEquals(item1ActualPrice,item1Price);
        Assert.assertEquals(item2ActualPrice,item2Price);

        driver.findElement(By.id("checkout")).click();

        driver.findElement(By.id("first-name")).sendKeys("Danilo");
        driver.findElement(By.id("last-name")).sendKeys("Vucetic");
        driver.findElement(By.id("postal-code")).sendKeys("11000");

        driver.findElement(By.id("continue")).click();

        String itemTotalPrice = driver.findElement(By.cssSelector(".summary_subtotal_label")).getText().replace("Item total: $","");
        double itemTotalPriceCalculated = Double.parseDouble(driver.findElement(By.xpath("//div[text()='"+item1+"']/../../div[2]/div")).getText().replace("$","")) + Double.parseDouble(driver.findElement(By.xpath("//div[text()='"+item2+"']/../../div[2]/div")).getText().replace("$",""));

        Assert.assertEquals(Double.parseDouble(itemTotalPrice),itemTotalPriceCalculated);

        driver.findElement(By.id("finish")).click();

        Assert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/checkout-complete.html");

    }

    @Test
    public void hoverExample(){

        driver.get("https://www.tehnomanija.rs/");

        Actions actions = new Actions(driver);

        actions.moveToElement(driver.findElement(By.xpath("//a[@href=\"/it-gaming\"]")))
                .moveToElement(driver.findElement(By.xpath("//a[@href=\"/it-gaming/konzole-i-gaming/gaming-slusalice\"]")))
                .click()
                .build()
                .perform();

    }

    @Test
    public void slideExample(){

        driver.get("https://jqueryui.com/slider/#rangemin");

        //prebacujemo se u frame u kojem se nalazi selektor
        driver.switchTo().frame(driver.findElement(By.cssSelector("[class=\"demo-frame\"]")));

        Actions actions = new Actions(driver);

        actions.dragAndDropBy(driver.findElement(By.cssSelector(".ui-slider-handle.ui-corner-all.ui-state-default")),51,0)
                .build()
                .perform();

        //vracamo se u glavni frame sa elementima
        driver.switchTo().defaultContent();

    }

    @Test
    public void dragAndDropExample(){

        driver.get("https://demo.guru99.com/test/drag_drop.html");

        Actions actions = new Actions(driver);

        actions.dragAndDrop(driver.findElement(By.xpath("//div[@class=\"item-page\"]/div/div/ul/li[2]/a")),driver.findElement(By.xpath("//ol[@id=\"amt7\"]")))
                .build()
                .perform();



    }

}
