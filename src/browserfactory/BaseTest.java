package browserfactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class BaseTest {

    public static WebDriver driver;
    public String browser = "Chrome";

    public void openBrowser(String baseUrl) {
//Logic for browser to open url in different browser
        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else {
            System.out.println("Please enter valid browser");
        }
        driver.get(baseUrl); // Get base url
        driver.manage().window().maximize();// Maximize the browser when open
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));// set time to load elements
    }

    //close browser
    public void closeBrowser() {
        driver.close();
    }

}
