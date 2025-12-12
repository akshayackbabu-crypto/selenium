package selenium_prgms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class xpathusingtestattributes {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//input[@name='login-button']")).click();
		WebElement logoutBtn=driver.findElement(By.xpath("//a[@id='logout_sidebar_link']"));
		Thread.sleep(3000);
		if(logoutBtn.isDisplayed())
		{
			System.out.println("logout button is displayed in home page");
			
		}
		else
		{
			System.out.println("logout button is not displayed in home page");
		}
		// TODO Auto-generated method stub

	}

}
