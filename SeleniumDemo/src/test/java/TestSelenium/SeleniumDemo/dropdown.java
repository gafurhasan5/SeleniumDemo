package TestSelenium.SeleniumDemo;
import org.openqa.selenium.By;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdown {
    public static void main(String[] args) throws InterruptedException {
       /*  //single select dropdown
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.sugarcrm.com/au/request-demo/");
        driver.manage().window().maximize();
        WebElement element=driver.findElement(By.id("input_1_84"));
       
       Select dropdown=new Select(element);
        WebElement fisrtelement=dropdown.getFirstSelectedOption();
        System.out.println(fisrtelement.getText());
       dropdown.selectByVisibleText("Angola");
       Thread.sleep(2000);
         dropdown.selectByIndex(3);
         Thread.sleep(2000);
          dropdown.selectByValue("AL");
          Thread.sleep(2000);
          dropdown.deselectAll();
          Thread.sleep(2000);
          driver.close();*/
    	
    	
    	// multi select dropdown
    	 WebDriver driver=new ChromeDriver();
         driver.get("https://demoqa.com/select-menu");
         driver.manage().window().maximize();
         WebElement element=driver.findElement(By.id("cars"));
        
        Select dropdown=new Select(element);
        dropdown.selectByVisibleText("Volvo");
        Thread.sleep(2000);
          dropdown.selectByIndex(3);
          Thread.sleep(2000);
           dropdown.selectByValue("opel");
           Thread.sleep(2000);
           dropdown.deselectAll();
        
    }
}
