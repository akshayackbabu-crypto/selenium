package selenium_prgms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class fileupload {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/upload");
		String filepath="C:\\Users\\user\\Downloads\\javanew.pptx";
		driver.findElement(By.id("file-upload")).sendKeys(filepath);
		driver.findElement(By.id("file-submit")).click();
		String text=driver.findElement(By.tagName("h3")).getText();
		System.out.println("upload status: "+text);
		Thread.sleep(3000);
		driver.quit();
		
		// TODO Auto-generated method stub

	}

}
