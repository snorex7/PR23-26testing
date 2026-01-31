import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.testng.annotations.*;

import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public abstract class BaseTest {

    @Parameters({"browser","headless"})
    @BeforeClass(alwaysRun = true)
    public void globalSetup(@Optional("chrome") String browser,
                            @Optional("false") String headless) {
        Configuration.baseUrl = "https://log.finalsurge.com";
        Configuration.timeout = 8000;

        Configuration.browser = browser;
        Configuration.headless = Boolean.parseBoolean(headless);

        Configuration.screenshots = true;
        Configuration.savePageSource = true;
    }

    @BeforeSuite(alwaysRun = true)
    public void generateAllureEnvironment() {
        try {
            String resultsDir = "target/allure-results";

            Path dir = Paths.get(resultsDir);
            Files.createDirectories(dir);

            Properties props = new Properties();
            props.setProperty("os.name", System.getProperty("os.name"));
            props.setProperty("os.version", System.getProperty("os.version"));
            props.setProperty("java.version", System.getProperty("java.version"));

            String browser = System.getProperty("selenide.browser", Configuration.browser);
            String headless = System.getProperty("selenide.headless", String.valueOf(Configuration.headless));

            props.setProperty("browser", browser);
            props.setProperty("headless", headless);
            props.setProperty("baseUrl", "https://log.finalsurge.com");

            try (OutputStream os = Files.newOutputStream(dir.resolve("environment.properties"))) {
                props.store(os, "Environment");
            }
        } catch (Exception e) {
            System.out.println("Cannot write environment.properties: " + e.getMessage());
        }
    }

    @BeforeMethod
    public void addAllureListener() {
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(true));
    }

    @AfterMethod(alwaysRun = true)
    public void removeAllureListener() {
        SelenideLogger.removeListener("AllureSelenide");
        closeWebDriver();
    }
}
