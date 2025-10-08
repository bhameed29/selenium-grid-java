package example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.*;

import java.net.URI;

public class MultipleTest {
    private WebDriver driver;

    @BeforeMethod
    public void setUp() throws Exception {
        String gridUrl = System.getProperty("GRID_URL", "http://localhost:4444/wd/hub");
        ChromeOptions options = new ChromeOptions();
        options.setAcceptInsecureCerts(true);
        driver = new RemoteWebDriver(URI.create(gridUrl).toURL(), options);
    }

    @Test(threadPoolSize = 3, invocationCount = 3)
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
