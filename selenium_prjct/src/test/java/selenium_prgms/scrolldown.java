package selenium_prgms;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class scrolldown {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("http://omayo.blogspot.com/");
		JavascriptExecutor JavaObject=(JavascriptExecutor)driver;
		JavaObject.executeScript("window.scrollBy(0,9000)");
		Thread.sleep(3000);
		JavaObject.executeScript("window.scrollBy(0,-9000)");
		Thread.sleep(3000);
		driver.close();

		
		

	}

}
