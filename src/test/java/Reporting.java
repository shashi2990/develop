import io.github.bonigarcia.wdm.config.DriverManagerType;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static io.github.bonigarcia.wdm.WebDriverManager.getInstance;

public class Reporting {
    static String searchCity(String[] args) {
        String city = args.length == 0 ? "Pune" : args[0].trim();
        if (city.isEmpty() || city.length() > 80) {
            throw new IllegalArgumentException("Provide a nonempty city name (max 80 characters)");
        }
        return city;
    }

    public static void main(String[] args) {
        String city = searchCity(args);
        getInstance(DriverManagerType.CHROME).setup();
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            driver.get("https://www.ndtv.com/");
            wait.until(ExpectedConditions.elementToBeClickable(By.id("h_sub_menu"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("WEATHER"))).click();
            WebElement search = wait.until(ExpectedConditions.elementToBeClickable(By.id("searchBox")));
            search.clear();
            search.sendKeys(city);
            wait.until(ExpectedConditions.elementToBeClickable(By.id(city))).click();
            // Match visible city text without interpolating the input into XPath.
            WebElement result = wait.until(d -> d.findElements(By.tagName("div")).stream()
                    .filter(el -> el.isDisplayed() && el.getText().trim().equals(city))
                    .findFirst().orElse(null));
            if (!result.getText().trim().equals(city)) {
                throw new AssertionError("Selected weather city did not match " + city);
            }
            result.click();
        } finally {
            driver.quit();
        }
    }
}
