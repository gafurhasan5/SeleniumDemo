package TestSelenium.SeleniumDemo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CountHyperlink {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\GAHASSAN\\Downloads\\chromedriver-win64\\chromedriver-win64//chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.calculator.net/");
		 List< WebElement >list=driver.findElements(By.tagName("a"));
		 System.out.println("Total links on WebPage: "+list.size());
		 for(WebElement el:list)
		 {
			 System.out.println("Total links Text: "+el.getText());
		 }
		 driver.close();
		 

	}

}
