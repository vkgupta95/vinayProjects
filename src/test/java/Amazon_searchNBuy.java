import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Amazon_searchNBuy {
	@Test
	public void mymethod1() throws InterruptedException {
	
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		WebElement contBtn=driver.findElement(By.xpath("//div[@class='a-row']"));
		Thread.sleep(3000);
		if (contBtn.isDisplayed()){
			contBtn.click();
		}
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("Air Conditioner");
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		driver.findElement(By.xpath("//div[@id='p_n_g-1003283795111/28237206031']/ul/span/span[2]")).click(); //4 start checkbox
		driver.findElement(By.xpath("//button[@name='submit.addToCart'][1]")).click(); //click on add to cart button of the first item displayed
		driver.findElement(By.xpath("//*[@id='nav-cart-count-container']")).click();
		boolean addedTocart = driver.findElement(By.xpath("//input[@name='proceedToRetailCheckout']")).isDisplayed();
		
		boolean itemAdded = true;
		
		Assert.assertEquals(addedTocart, itemAdded);
		System.out.println("end");
		
	}
}


