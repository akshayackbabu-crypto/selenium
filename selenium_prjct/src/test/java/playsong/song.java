package playsong;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;

import pom.pom3;

public class song {
public static void playsong(WebDriver driver)
{
	pom3.searcharea(driver).sendKeys("manju pole");
	pom3.searchbutton(driver).click();
	pom3.thumbnail(driver).click();
}
}
