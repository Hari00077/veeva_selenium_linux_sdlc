package veeva;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class App1 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            driver.get("https://www.wikipedia.org");

            WebElement searchBox = driver.findElement(By.cssSelector("input#searchInput"));
            searchBox.sendKeys("Selenium (software)");

            WebElement searchButton = driver.findElement(By.cssSelector("button[type='submit']"));
            searchButton.click();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            WebElement heading = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1#firstHeading"))
            );

            if (heading.isDisplayed()) {
                System.out.println("Wikipedia article page is displayed!");
            } else {
                System.out.println("Wikipedia article page is NOT displayed!");
            }

            Thread.sleep(5000);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
