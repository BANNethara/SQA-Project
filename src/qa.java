import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import java.util.concurrent.TimeUnit;

public class qa {
    public static void main(String[] args) {
        // Set the WebDriver path
        System.setProperty("webdriver.edge.driver", "C:\\Users\\Asus\\Downloads\\edgedriver_win64\\msedgedriver.exe");

        // Initialize the Edge driver
        WebDriver driver = new EdgeDriver();

        // Maximize the window
        driver.manage().window().maximize();

        // Add implicit wait
        //driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);

        // Navigate to the OrangeHRM login page
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Enter username and password
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");

        // Click the login button
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // Validate login success by checking the URL
        if (driver.getCurrentUrl().contains("/dashboard")) {
            System.out.println("Login successful");


           // driver.findElement(By.xpath("//span[text()='My Info']")).click();

            // Additional actions can be performed on the new page here
            System.out.println("Navigated to My Info page.");
        } else {
            System.out.println("Login failed");
        }

        // Close the browser
        //driver.quit();
    }
}
