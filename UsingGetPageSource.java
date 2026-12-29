package besics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingGetPageSource {
	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.youtube.com/");
		String title=driver.getTitle();
		System.out.println(title);
		
		//Storing and fetching the title of Current URL...
		String titlleOfCurrentPage=driver.getCurrentUrl();
		System.out.println(titlleOfCurrentPage);
		
		//Storing and fetching the Source code of the Web page...
		String sourceCode=driver.getPageSource();
		System.out.println(sourceCode);

	}
}
