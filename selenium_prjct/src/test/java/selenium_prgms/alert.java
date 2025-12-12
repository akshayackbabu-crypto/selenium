package selenium_prgms;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class alert {

	public static void main(String[] args) throws InterruptedException {
		
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.get("https://demo.guru99.com/V2/webpages/DeleteCustomerInput.php");
	driver.findElement(By.name("cusid")).sendKeys("53920");
	driver.findElement(By.name("AccSubmit")).click();
	Alert alert=driver.switchTo().alert();
	String alertMessage=driver.switchTo().alert().getText();
	System.out.println("alert message is:"+alertMessage);
	Thread.sleep(5000);
	alert.accept();
	alert.dismiss();	
	

	}

}
