package DataProvider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class dataprovider {
	public static WebDriver driver;
	public Select sc;
	@BeforeSuite
	@Parameters({"browser","url"})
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
	
	@Test(dataProvider="data")
	public void loginApp(String User,String password) throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.id("username")).sendKeys(User);
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.id("login")).click();
//		Thread.sleep(3000);
//		driver.navigate().back();
	}
	
	@org.testng.annotations.DataProvider(name="data")
	String [][] LoginData(){
		String	data[][] ={
				{"SaiSuresh","saisuresh"},	//passed
				{"ramesh","ramesh12"},		//passed
				{"anurag","Sai@123"},		//passed
				{"saisuresh","Sai@123"}	
			};
		return data;
		
	}

}

