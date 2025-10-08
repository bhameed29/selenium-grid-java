package example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.*;

import java.net.URI;

public class GridTest {
    private WebDriver driver;

    @BeforeMethod
    public void setUp() throws Exception {
        // Read from surefire system properties (defaults set in pom.xml)
        String gridUrl = System.getProperty("GRID_URL", "http://localhost:4444/wd/hub");

        ChromeOptions options = new ChromeOptions();
        options.setAcceptInsecureCerts(true);

        driver = new RemoteWebDriver(URI.create(gridUrl).toURL(), options);
    }

    @Test
    public void titleContainsExample() {
        driver.get("https://example.com/");
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("example"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null)
            driver.quit();
    }
}
