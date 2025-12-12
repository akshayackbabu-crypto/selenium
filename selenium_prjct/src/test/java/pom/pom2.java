package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class pom2 {
	public static WebElement username(WebDriver driver) {
	WebElement web=driver.findElement(By.name("user-name"));
	return web;
}

	public static WebElement password(WebDriver driver) {
	WebElement web=driver.findElement(By.name("password"));
	return web;
	}
	public static WebElement login(WebDriver driver) {
		WebElement web=driver.findElement(By.name("login-button"));
		return web;
	}

}
