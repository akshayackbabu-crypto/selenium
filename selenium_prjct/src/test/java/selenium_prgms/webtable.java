package selenium_prgms;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class webtable {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("C:\\Users\\user\\Desktop/webtable.html");
		List<WebElement>allRows=driver.findElements(By.xpath("//tr"));
		int totalRows=allRows.size();
		System.out.println("total number of rows present in the table is:"+totalRows);
		
		List<WebElement>allColumns=driver.findElements(By.xpath("//th"));
		int totalColumns=allColumns.size();
		System.out.println("total number of columns present in the table is:"+totalColumns);
		
		
		List<WebElement>allCells=driver.findElements(By.xpath("//th|//td"));
		int totalCells=allCells.size();
		System.out.println("total number of cells present in the table is:"+totalCells);
		
		
		int sum=0;
		int countnumbervalue=0;
		for(WebElement cell : allCells) {
			String cellvalue=cell.getText();
			try {
				int number=Integer.parseInt(cellvalue);
				System.out.println(""  +number);
				countnumbervalue++;
				sum=sum+number;
			}catch(Exception e) {
				
				
			}
		}
		System.out.println("total count of numeric value is: "  +countnumbervalue);
		System.out.println("total sum of all numeric value is: "  +sum);
		
		
		
		
		
		
		// TODO Auto-generated method stub

	}

}
