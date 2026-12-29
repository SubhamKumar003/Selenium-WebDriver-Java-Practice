package besics;



import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingManageMethod {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		//Maximizing the Window....
	//	driver.manage().window().maximize();
		driver.get("https://www.youtube.com/");
		//Minimizing the window....
	//	driver.manage().window().minimize();
		
		//MAking Full Screen 
	//	driver.manage().window().fullscreen();
		
		//Getting Size of the window...
		Dimension size=driver.manage().window().getSize();
		System.out.println("Width: "+size.width);
		System.out.println("Hight: "+size.height);
	//	System.out.println(size);
		
		//Setting size of the window....
		Dimension d=new Dimension(600,800);
		driver.manage().window().setSize(d);
		//Getting Size of the window...
				Dimension size1=driver.manage().window().getSize();
				System.out.println("Width: "+size1.width);
				System.out.println("Hight: "+size1.height);
				
				
		//Setting the size...
		Point p1=new Point(15,14);
		driver.manage().window().setPosition(p1);
		
		//Getting position of window....
	//	Point p=driver.manage().window().getPosition();
	//  System.out.println(p);
		System.out.println("X axis position: "+p1.x);
		System.out.println("Y axis position: "+p1.y);
	}
}
