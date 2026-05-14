package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.edge.EdgeDriver;

import org.testng.annotations.AfterMethod;

import org.testng.annotations.BeforeMethod;

import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

import utils.ConfigReader;

public class BaseTest {

    public WebDriver driver;

    @Parameters("browser")

    @BeforeMethod

    public void setup(
            String browser) {

        if(browser.equalsIgnoreCase(
                "chrome")) {

            WebDriverManager
                    .chromedriver()
                    .setup();

            driver =
                    new ChromeDriver();
        }

        else if(browser.equalsIgnoreCase(
                "edge")) {

            WebDriverManager
                    .edgedriver()
                    .setup();

            driver =
                    new EdgeDriver();
        }

        driver.manage().window()
                .maximize();

        driver.manage().timeouts()
                .implicitlyWait(
                        Duration.ofSeconds(10));

        driver.get(
                ConfigReader.getProperty(
                        "url"));
    }

    @AfterMethod

    public void teardown() {

        if(driver != null) {

            driver.quit();
        }
    }
}