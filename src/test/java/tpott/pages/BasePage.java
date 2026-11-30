package tpott.pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Classe de base des Page Objects : détient le driver, les attentes communes
 * et initialise les annotations @FindBy via PageFactory.
 */
public abstract class BasePage {

    protected static final String BASE_URL =
            System.getProperty("tpott.baseurl", "http://localhost:8080/TPOTT2026-1.0-SNAPSHOT");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /** Attend que l'élément soit visible et le retourne. */
    protected WebElement waitForVisible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    /** Attend que la liste d'éléments (allouée par @FindBy) ne soit pas vide. */
    protected List<WebElement> waitForNonEmpty(List<WebElement> elements) {
        return wait.until(d -> elements.isEmpty() ? null : elements);
    }

    /** Attend que l'élément localisé par locator soit visible. */
    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}
