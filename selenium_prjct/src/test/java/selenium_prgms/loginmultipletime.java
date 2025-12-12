package selenium_prgms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class loginmultipletime {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		for(int i=0;i<=5;i++)
		{
			WebDriver driver=new ChromeDriver();
			try
			{
				driver.get("https://www.saucedemo.com/");
				Thread.sleep(3000);
				driver.findElement(By.name("user-name")).sendKeys("standard_user");
				driver.findElement(By.name("password")).sendKeys("secret_sauce");
				driver.findElement(By.name("login-button")).click();
				Thread.sleep(3000);
				
				
			}catch(Exception e) {
				System.out.println("error on iteration "+ i + " : " +e.getMessage());
			}finally {
				driver.quit();
			}
		}
		// TODO Auto-generated method stub

	}

}
