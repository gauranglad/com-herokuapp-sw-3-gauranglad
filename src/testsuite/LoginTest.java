package testsuite;

import browserfactory.BaseTest;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;

public class LoginTest extends BaseTest {
    String baseUrl = "http://the-internet.herokuapp.com/login";

    @Before
    public void browserOpen() {
        //open browser with baseurl
        openBrowser(baseUrl);
    }

    @Test
    public void userShouldLoginSuccessfullyWithValidCredentials() {
        //Locate username field and gill the username
        driver.findElement(By.name("username")).sendKeys("tomsmith");
        //Locate password field and fill the password
        driver.findElement(By.name("password")).sendKeys("SuperSecretPassword!");
        //Locate login button and click on in
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        //Locate heading and find get the value of heading
        String actualMessage = driver.findElement(By.xpath("//h2")).getText();
        String expectedMessage = "Secure Area";
        //Compare actual heading and expected heading
        Assert.assertEquals("Heading not as per requirement", expectedMessage, actualMessage);
        driver.findElement(By.xpath("//i[@class='icon-2x icon-signout']")).click();
        //Remove the extra "x" from message
        String logOutMessage = driver.findElement(By.id("flash")).getText().split("\n")[0].trim();
        String logOutExpected = "You logged out of the secure area!";
        //Verify actual and expected message
        Assert.assertEquals("Message not display as per requirement", logOutExpected, logOutMessage);
    }

    @Test
    public void verifyTheUsernameErrorMessage() {
        //Locate username field and gill the username
        driver.findElement(By.name("username")).sendKeys("tomsmith1");
        //Locate password field and fill the password
        driver.findElement(By.name("password")).sendKeys("SuperSecretPassword!");
        //Locate login button and click on in
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        //Remove the extra "x" from message
        String logOutMessage = driver.findElement(By.id("flash")).getText().split("\n")[0].trim();
        String logOutExpected = "Your username is invalid!";
        //Verify actual and expected message
        Assert.assertEquals("Message not display as per requirement", logOutExpected, logOutMessage);
    }

    @Test
    public void verifyThePasswordErrorMessage() {
        //Locate username field and gill the username
        driver.findElement(By.name("username")).sendKeys("tomsmith");
        //Locate password field and fill the password
        driver.findElement(By.name("password")).sendKeys("SuperSecretPassword");
        //Locate login button and click on in
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        //Remove the extra "x" from message
        String logOutMessage = driver.findElement(By.id("flash")).getText().split("\n")[0].trim();
        String logOutExpected = "Your password is invalid!";
        //Verify actual and expected message
        Assert.assertEquals("Message not display as per requirement", logOutExpected, logOutMessage);
    }

    @After
    public void browserClose() {
        //close the browser
        closeBrowser();
    }
}
