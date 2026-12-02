package tpott;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
    @DisplayName("La page home s'affiche avec ses éléments")
    void verifierPageHomeAffichee() {
        home.ouvrir();
        assertTrue(home.estChargee(), "Le titre de la page doit être 'Home Page'");
    }
    @Test
    @DisplayName("recherche infructueuse")
    void rechercheInfructueuse() {
        home.ouvrir();
        ItemPage resultat = home.rechercher("jupe");
        String msg = resultat.recupereMesssageVide();
        assertEquals("Pas de resultat.",msg);    
    }
    @Test
    @DisplayName("recherche jeans")
    void rechercheJeans() {
        home.ouvrir();
        ItemPage resultat = home.rechercher("Jeans");
        int nb = resultat.nbResultats();
        assertEquals(2,nb);
        assertTrue(resultat.verifierNom("Jeans"));
  
    }
    @Test
    @DisplayName("recherche jeans, vérification msg")
    void rechercheJeansMsg() {
        home.ouvrir();
        ItemPage resultat = home.rechercher("Jeans");
        
        assertEquals("Nombre de resultats: 2 items",resultat.recupererMessageResultat());
       
  
    }



    @Test
    @DisplayName("La recherche d'un item mène à la page de résultats")
    void verifierPageItemAffichee() {
        home.ouvrir();
        ItemPage itemPage = home.rechercher("T-Shirt");
        assertTrue(itemPage.estChargee());
    }

    @Test
    @DisplayName("Vérifier qu'il y a 5 produits")
    void listeProduits5produits() {
        home.ouvrir();
        ProduitsPage produitsPage = home.ouvrirProduits();
        assertEquals(5, produitsPage.recupereLeNombreDeProduits(), "La liste doit contenir 5 produits");
    }
    @Test
    @DisplayName("Vérifier qu'il y a 5 produits")
    void listeProduits5produitsMsg() {
        home.ouvrir();
        ProduitsPage produitsPage = home.ouvrirProduits();
        assertEquals("Nombre de resultats: 5 items", produitsPage.recupererMsgResultat(), "La liste doit contenir 5 produits");
    }
    @Test
    @DisplayName("Choisir 2 produits et faire la somme")
    void choisirProduitEtCalculerLeTotal() {
        home.ouvrir();
        ProduitsPage produitsPage = home.ouvrirProduits();
        produitsPage.selectionneProduit("T-Shirt");
        produitsPage.selectionneProduit("Jacket");
        String total = produitsPage.calculeEtRecupereLeTotal();
        assertEquals("Total Price: 79.98",total);

        
    }

    @Test
    @DisplayName("Le bouton Liste Produits mène à la page des produits")
    void listeProduitsCount() {
        home.ouvrir();
        ProduitsPage produitsPage = home.ouvrirProduits();
        assertEquals(5, produitsPage.recupereLeNombreDeProduits(), "La liste doit contenir 5 produits");
    }
    


}
