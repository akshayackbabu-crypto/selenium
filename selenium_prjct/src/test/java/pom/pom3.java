package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import selenium_prgms.webelement;

public class pom3 {
	public static WebElement searcharea(WebDriver driver) {
		WebElement web=driver.findElement(By.name("search_query"));
		return web;
	}
	public static WebElement searchbutton(WebDriver driver) {
		WebElement web=driver.findElement(By.xpath("//*[@id=\"center\"]/yt-searchbox/button/span/span/div"));
		return web;
	}
	public static WebElement thumbnail(WebDriver driver) {
		WebElement web=driver.findElement(By.xpath("//*[@id=\"video-title\"]/yt-formatted-string"));
		return web;
	}

}
