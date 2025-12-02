import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonACAutomation {
    public static void main(String[] args) {
        // Set path to chromedriver executable if required
        // System.setProperty("webdriver.chrome.driver", "/path/to/chrome driver");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
       // WebDriverWait wait = new WebDriverWait(driver, 5);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            // Step 1: Open Amazon India
            driver.get("https://www.amazon.in");
            
            WebElement contBtn=driver.findElement(By.xpath("//div[@class='a-row']"));
            if (contBtn.isDisplayed()){
    			contBtn.click();
    		}
            // Step 2: Search for "air conditioner"
            WebElement searchBox = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("twotabsearchtextbox"))
            );
            searchBox.sendKeys("air conditioner");
            searchBox.sendKeys(Keys.RETURN);

            // Step 3: Filter by 4 star rating
            WebElement fourStarFilter = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[contains(text(),'4 Star')]")
                )
            );
            fourStarFilter.click();

            // Step 4: Select first item from results
            WebElement firstItem = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("(//div[@data-component-type='s-search-result']//h2/a)[1]")
                )
            );
            firstItem.click();

            // Step 5: Switch to new tab if item opens in one
            for(String windowHandle : driver.getWindowHandles()) {
                driver.switchTo().window(windowHandle);
            }

            // Step 6: Click "Add to Cart"
            WebElement addToCartBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.id("add-to-cart-button")
                )
            );
            addToCartBtn.click();

            // Step 7: Go to Cart
            WebElement cartBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.id("nav-cart")
                )
            );
            cartBtn.click();

            // Step 8: Proceed to checkout
            WebElement proceedBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//input[@name='proceedToRetailCheckout']")
                )
            );
            proceedBtn.click();
        } finally {
            // Close browser after steps
            driver.quit();
        }
    }
}
