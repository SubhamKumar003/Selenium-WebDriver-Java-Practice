package besics;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class UsinggGetTitle {
	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.youtube.com/");
		
		//Storing and fetching the name of URL.....
		String title=driver.getTitle();
		System.out.println(title);
	}
}
