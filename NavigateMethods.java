package besics;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateMethods {

	public static void main(String[] args) throws InterruptedException, MalformedURLException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.swiggy.com/restaurants");
		
		//Navigate to privious page...
		driver.navigate().back();
		Thread.sleep(3000);
		//Navigate to next page...
		driver.navigate().forward();
		//Refreshing the webpage...
		driver.navigate().refresh();
		//Navigate to new webpage...
		driver.navigate().to("");
		driver.navigate().to(new URL("https://www.zomato.com/india"));
	}

}
