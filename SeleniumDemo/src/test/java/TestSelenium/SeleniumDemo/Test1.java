package TestSelenium.SeleniumDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chromium.ChromiumDriver;

public class Test1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Set the chrome dirver
		System.setProperty("webdriver.chrome.driver","C:\\Users\\GAHASSAN\\Downloads\\chromedriver-win64\\chromedriver-win64//chromedriver.exe");
		//open the driver
		WebDriver driver =new ChromeDriver();
		//command to open web  Page
		driver.get("https://www.saucedemo.com/");
		//find  Element by Id username
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		// find password by Id
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
        String title= driver.getTitle();
        System.out.println("Page of Title: "+title);
         String url=driver.getCurrentUrl();
         System.out.println("Page of Url: "+url);
		driver.close();

	}

}
