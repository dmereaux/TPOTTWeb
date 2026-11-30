package tpott.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object de la page d'accueil : /home
 * Contient le formulaire de recherche d'item et le bouton "Liste Produits".
 */
public class HomePage extends BasePage {

    public static final String URL = BASE_URL + "/home";

    @FindBy(how = How.ID, using = "item")
    private WebElement champItem;

    @FindBy(how = How.XPATH, using = "//div[@id='Recherche']//button[@type='submit']")
    private WebElement boutonRechercher;

    @FindBy(how = How.XPATH, using = "//div[@id='ListProduits']//button[@type='submit']")
    private WebElement boutonListeProduits;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    /** Ouvre la page d'accueil et vérifie qu'elle est chargée. */
    public HomePage ouvrir() {
        driver.get(URL);
        waitForVisible(champItem);
        return this;
    }

    public boolean estChargee() {
        return "Home Page".equals(driver.getTitle());
    }

    /** Saisit un item et lance la recherche ; retourne la page de résultats (PageFactory). */
    public ItemPage rechercher(String item) {
        waitForVisible(champItem).sendKeys(item);
        boutonRechercher.click();
        return PageFactory.initElements(driver, ItemPage.class);
    }

    /** Clique sur "Liste Produits" ; retourne la page des produits (PageFactory). */
    public ProduitsPage ouvrirProduits() {
        boutonListeProduits.click();
        return PageFactory.initElements(driver, ProduitsPage.class);
    }
}
