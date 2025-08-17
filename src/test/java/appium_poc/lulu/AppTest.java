package appium_poc.lulu;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class AppTest {
    
    private AndroidDriver driver;
    
    @BeforeTest
    public void setup() throws InterruptedException {
        // Wait for emulator to be fully booted
        Thread.sleep(10000);
    }
    
    @Test
    public void shouldAnswerWithTrue() throws MalformedURLException, URISyntaxException {
        Assert.assertTrue(true);
        UiAutomator2Options options = new UiAutomator2Options();
        options.setAvd("Pixel_9_API_35");
        options.setApp("C:\\Users\\Lenovo\\eclipse-workspace\\lulu\\src\\test\\java\\resources\\ApiDemos-debug.apk");
        
        // Add automation name and additional capabilities
        options.setAutomationName("UiAutomator2");
        options.setNoReset(false);
        options.setAutoGrantPermissions(true);
        
        // Set longer timeouts
        options.setNewCommandTimeout(Duration.ofSeconds(60));
        options.setAdbExecTimeout(Duration.ofSeconds(60));
        
        driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
        
        // Add a small wait after driver creation
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        driver.quit();
    }
}