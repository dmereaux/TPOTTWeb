package tpott;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.time.Duration;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.PageFactory;
import tpott.pages.HomePage;
import tpott.pages.ItemPage;
import tpott.pages.ProduitsPage;


@DisplayName("Page d'accueil")
class OttWebTest {
	private WebDriver driver;
	private HomePage home;  
	@BeforeEach
    public void beforeEach() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("tpott.headless", "false"))) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
		home = PageFactory.initElements(driver, HomePage.class);

    }

    @AfterEach
    public void afterEach() {
        driver.quit();
    }

    @Test
    @DisplayName("La recherche d'un item mène à la page de résultats")
    void verifierPageItemAffichee() {
    	fail("Not yet implemented");
    }

    @Test
    @DisplayName("Vérifier qu'il y a 5 produits")
    void listeProduits5produitsMsg() {
    	fail("Not yet implemented");
    }
    @Test
    @DisplayName("Choisir 2 produits et faire la somme")
    void choisirProduitEtCalculerLeTotal() {
    	fail("Not yet implemented");
    }

    @Test
    @DisplayName("Le bouton Liste Produits mène à la page des produits")
    void listeProduitsCount() {
        home.ouvrir();
        ProduitsPage produitsPage = home.ouvrirProduits();
        assertEquals(5, produitsPage.recupereLeNombreDeProduits(), "La liste doit contenir 5 produits");
    }
    
}
