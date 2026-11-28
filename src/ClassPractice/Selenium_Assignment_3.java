package ClassPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_Assignment_3 {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\PC\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://fast.com");
		driver.manage().window().maximize();
		Thread.sleep(15000);
		WebElement w= driver.findElement(By.xpath("//*[@id='speed-value']"));
		System.out.println("speed="+w.getText());
		driver.close();
	}
}
