import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;

public class NextStepAITest {
    public static void main(String[] args) {
        System.out.println("=== STARTING NEXTSTEP-AI CHECK: 148.100.76.140 ===");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--remote-allow-origins=*");
        // Required for testing via IP address
        options.addArguments("--ignore-certificate-errors");

        WebDriver driver = null;

        try {
            System.out.println("STEP 1: Initializing Chrome...");
            driver = new ChromeDriver(options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

            System.out.println("STEP 2: Navigating to https://148.100.76.140/...");
            driver.get("https://148.100.76.140/");

            System.out.println("STEP 3: Verifying Page Content...");
            String title = driver.getTitle();
            System.out.println("RESULT: Page Title is: " + (title.isEmpty() ? "No Title Found" : title));

            // Validation logic
            if (driver.getPageSource().contains("NextStep-AI") || !title.isEmpty()) {
                System.out.println("STATUS: SUCCESS - NextStep-AI is online.");
            } else {
                System.out.println("STATUS: WARNING - Page loaded but content mismatch.");
            }

        } catch (Exception e) {
            System.out.println("!!! CRITICAL FAILURE: Server Unreachable !!!");
            e.printStackTrace();
            System.exit(1);
        } finally {
            if (driver != null) {
                driver.quit();
            }
            System.out.println("=== TEST FINISHED ===");
        }
    }
}