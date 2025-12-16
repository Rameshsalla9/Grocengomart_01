package ParallelTest;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.*;

public class cococarttest {


	public static WebDriver driver;
	public Select sc;
	@BeforeTest
	@Parameters({"browsers","url"})
	public void OpenApplication(String br,String URL) {
		if(br.equals("chrome")) {
			driver = new ChromeDriver();
		}
		else if(br.equals("edge")) {
			driver = new EdgeDriver();
		}
		else if(br.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		
		driver.get(URL);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}

	@Test
	public void TitleApplication() {
		System.out.println( driver.getTitle());
	}
	
	@AfterTest
	public void CloseApplication()
	{
		driver.close();
	}
}
	
	

