package selenium_prgms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class webelement {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com");
		String title=driver.getTitle();
		System.out.println("the title of the page is"+title);
		String currenturl=driver.getCurrentUrl();
		System.out.println("the url of page is"+currenturl);
		String pagesource=driver.getPageSource();
		System.out.println("the source code of page is"+pagesource);
		Thread.sleep(3000);
		driver.close();

	}

}
