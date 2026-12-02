package tpott.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

/**
 * Page Object de la page de résultat de recherche (RechercheServlet).
 * Table #table avec les colonnes ID / Name / Price / Popular,
 * ou une ligne "No results found." quand l'item est inconnu.
 */
public class ItemPage extends BasePage {

    private static final By TABLE = By.id("table");

    /** Toutes les lignes de la table (en-tête inclus). */
    @FindBy(how = How.XPATH, using = "//table[@id='table']//tr")
    private List<WebElement> lignes;
    
    /** Toutes les lignes de la table (en-tête inclus). */
    @FindBy(how = How.XPATH, using = "//*[@id='table']/tbody/tr/td[2]")
    private List<WebElement> noms;

    /** Ligne affichée quand aucun résultat (colspan=4). */
    @FindBy(how = How.XPATH, using = "//table[@id='table']//td[@colspan='4']")
    private WebElement rienTrouve;
    
    @FindBy(how = How.ID, using = "nb")
	private WebElement msgResultat;

    /** Une ligne de résultat. */
    public record ProductRow(String id, String name, String price, String popular) {
        public boolean isPopular() {
            return "Yes".equalsIgnoreCase(popular);
        }
    }
    public boolean verifierNom(String name)
    {
    	for(WebElement nom : noms)
    	{
    		if (!nom.getText().contains(name))
    		{
    			return false;
    		}
    	}
    	return true;
    }

    public ItemPage(WebDriver driver) {
        super(driver);
        waitForVisible(TABLE); // la table doit être affichée
    }

    public boolean estChargee() {
        // le titre "Résultat" est renvoyé avec un encodage altéré par la servlet :
        // on se fie donc à la présence de la table de résultats
        return !lignes.isEmpty();
    }

    /** Lit toutes les lignes de résultat (hors en-tête et ligne "No results found."). */
    public List<ProductRow> getResults() {
        return lignes.stream()
                .filter(row -> row.findElements(By.tagName("th")).isEmpty())   // ignore l'en-tête
                .filter(row -> row.findElements(By.tagName("td")).size() == 4) // ignore "No results found."
                .map(row -> {
                    List<WebElement> cells = row.findElements(By.tagName("td"));
                    return new ProductRow(
                            cells.get(0).getText().trim(),
                            cells.get(1).getText().trim(),
                            cells.get(2).getText().trim(),
                            cells.get(3).getText().trim());
                })
                .toList();
    }

    public int nbResultats() {
        return getResults().size();
    }

    /** Retourne la ligne dont le nom correspond (insensible à la casse), ou null. */
    public ProductRow rechercherParNom(String name) {
        return getResults().stream()
                .filter(r -> r.name().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }


    public String recupereMesssageVide() {
        return rienTrouve.getText().trim();
    }

	public String recupererMessageResultat() {
		// TODO Auto-generated method stub
		return msgResultat.getText();
	}
}
