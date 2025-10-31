package TestSelenium.SeleniumJava;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTestCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("wedriver.chrome.driver", "C:\\Users\\GAHASSAN\\Downloads\\chromedriver-win64\\chromedriver-win64//chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		

	}

}
