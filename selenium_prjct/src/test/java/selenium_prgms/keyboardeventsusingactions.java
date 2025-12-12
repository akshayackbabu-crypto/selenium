package selenium_prgms;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class keyboardeventsusingactions {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/text-box");
		Actions actions=new Actions(driver);
		WebElement fullname=driver.findElement(By.id("userName"));
		fullname.sendKeys("mr.peter");
		WebElement email=driver.findElement(By.id("userEmail"));
		email.sendKeys("peter@toolsqa.com");
		WebElement currentaddress=driver.findElement(By.id("currentAddress"));
		currentaddress.sendKeys("43 school lane london EC71 9G0");
		actions.keyDown(Keys.CONTROL);
		actions.sendKeys("a");
		actions.keyUp(Keys.CONTROL);
		actions.build().perform();
		
		actions.keyDown(Keys.CONTROL);
		actions.sendKeys("c");
		actions.keyUp(Keys.CONTROL);
		actions.build().perform();
		
		actions.sendKeys(Keys.TAB);
		actions.build().perform();
		
		actions.keyDown(Keys.CONTROL);
		actions.sendKeys("v");
		actions.keyUp(Keys.CONTROL);
		actions.build().perform();
		
		
		WebElement permenentaddress=driver.findElement(By.id("permanentAddress"));
		assertEquals(currentaddress.getAttribute("value"),permenentaddress.getAttribute("value"));
		
		
		
		
		// TODO Auto-generated method stub

	}

	private static void assertEquals(@Nullable String attribute, @Nullable String attribute2) {
		// TODO Auto-generated method stub
		
	}

}
