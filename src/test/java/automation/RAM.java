package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class RAM {

    WebDriver driver;
    String baseUrl = "https://www.acesystems.com/";

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(baseUrl);
    }

    @Test(priority = 1, enabled = true)
    public void testCustomerLogin() {
       

        driver.findElement(By.xpath("//a[text()='Customer Login']")).click();

        driver.findElement(By.xpath("//input[@id='username']")).sendKeys("your_username");
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("your_password");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

       
    }

    @Test(priority = 2, enabled = true)
    public void testCreateNewCustomerAccount() {
        driver.get(baseUrl);  // go back to home or appropriate page

        // Click on “Create New Customer Account” link/button
        driver.findElement(By.xpath("//a[text()='Create New Customer Account']")).click();

        // Fill signup form — example fields
        driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys("FirstName");
        driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys("LastName");
        driver.findElement(By.xpath("//input[@name='email']")).sendKeys("test@example.com");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("MySecurePass123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // Add verification/assertion (e.g. confirmation message or redirection)
        // Assert.assertTrue( ... );
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}