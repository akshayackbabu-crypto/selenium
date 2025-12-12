package script;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;
import pom.pom1;

public class script1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		ChromeOptions options=new ChromeOptions();
		driver.get("https://www.google.com/");
		pom1.searcharea(driver).sendKeys("flowers");
		driver.manage().timeouts().implicitlyWait(50,TimeUnit.SECONDS);
		pom1.searchbutton(driver).click();
		Thread.sleep(10000);
		driver.close();
		
		// TODO Auto-generated method stub

	}

}
