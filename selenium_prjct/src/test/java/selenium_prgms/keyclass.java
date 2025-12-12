package selenium_prgms;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class keyclass {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.medlablive.in");
		driver.findElement(By.id("user_name")).sendKeys("demo");
		WebElement elementuser=driver.findElement(By.id("user_name"));
		elementuser.sendKeys(Keys.TAB);
		driver.findElement(By.id("password")).sendKeys("demo1212");
		WebElement elementpass=driver.findElement(By.id("password"));
		elementpass.sendKeys(Keys.TAB);
		WebElement elementclick=driver.findElement(By.name("Login"));
		elementclick.sendKeys(Keys.ENTER);
		Thread.sleep(3000);
		driver.close();
		
		
		// TODO Auto-generated method stub

	}

}
