package selenium_prgms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class testattributes {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/login/");
		String attribute=driver.findElement(By.name("email")).getAttribute("name");
		System.out.println("Attribute:"+attribute);
		String tagname=driver.findElement(By.name("email")).getTagName();
		System.out.println("tagname:"+tagname);	

	}
	
}
