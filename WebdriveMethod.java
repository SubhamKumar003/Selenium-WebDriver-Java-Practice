package besics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebdriveMethod {

	public static void main(String[] args) {
		// Launching the Browser....
		WebDriver driver=new ChromeDriver();
		//Triggering the Browser....
		driver.get("https://www.youtube.com/");
	}

}
