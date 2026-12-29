package besics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseQuit {
	public static void main(String[] args) throws InterruptedException {
		//launching the browse
		WebDriver driver =new ChromeDriver();
		
		//trigering the URL...
		driver.get("https://www.youtube.com/");
		Thread.sleep(2000);
		
		//
		driver.findElement(By.id("compare")).click();
		//driver.navigate().back();
		//driver.navigate().to("");
		//driver.close();
	}
}
