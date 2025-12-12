package selenium_prgms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class draganddrop1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		WebElement source=driver.findElement(By.xpath("//*[@id=\"fourth\"]"));
		WebElement target=driver.findElement(By.xpath("//*[@id=\"amt7\"]/li"));
		Actions act=new Actions(driver);
		act.dragAndDrop(source, target).perform();
		Thread.sleep(3000);
		driver.close();
		
		// TODO Auto-generated method stub

	}
}