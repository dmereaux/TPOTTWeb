package tpott.pages;

import java.util.Iterator;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

/**
 * Page Object de la page des produits (ProduitsServlet).
 * Table #clothingTable avec une checkbox par produit (data-price),
 * bouton "Calculer" et affichage du total dans #totalPrice.
 */
public class ProduitsPage extends BasePage {

    private static final By TABLE = By.id("clothingTable");

    /** Lignes produits (une checkbox par ligne, en-tête exclu). */
    @FindBy(how = How.XPATH, using = "//table[@id='clothingTable']//tr[td/input[@class='clothingCheckbox']]")
    private List<WebElement> lignesProduits;

    /** Toutes les checkboxes de sélection des produits. */
    @FindBy(how = How.CLASS_NAME, using = "clothingCheckbox")
    private List<WebElement> checkboxes;
    
    /** Toutes les noms des produits. */
    @FindBy(how = How.XPATH, using = "//*[@id=\"clothingTable\"]//tr/td[3]")
    private List<WebElement> nomProduits;


    @FindBy(how = How.XPATH, using = "//body/button[@type='button']")
    private WebElement boutonCalculer;

    @FindBy(how = How.ID, using = "totalPrice")
    private WebElement affichageTotal;
    
    @FindBy(how = How.ID, using = "nb")
	private WebElement msgResultat;

    /** Une ligne produit. */
    public record Product(String id, String name, String price, String popular, WebElement checkbox) {
    }

    public ProduitsPage(WebDriver driver) {
        super(driver);
        waitForVisible(TABLE);
    }

    public boolean estChargee() {
        return driver.getTitle().contains("Resultat");
    }

    /** Lit les lignes produits. */
    public List<Product> recupereLesProduits() {
        return lignesProduits.stream()
                .map(row -> {
                    List<WebElement> cells = row.findElements(By.tagName("td"));
                    return new Product(
                            cells.get(1).getText().trim(),
                            cells.get(2).getText().trim(),
                            cells.get(3).getText().trim(),
                            cells.get(4).getText().trim(),
                            row.findElement(By.cssSelector("input.clothingCheckbox")));
                })
                .toList();
    }

    public int recupereLeNombreDeProduits() {
        return lignesProduits.size();
    }

    /** Coche la checkbox du produit dont le nom est donné. */
    public ProduitsPage selectionneProduit(String name) {
		Iterator<WebElement> it = checkboxes.iterator();
    	for(WebElement ligne : nomProduits)
    	{
    		WebElement checkbox = it.next();
    		if (ligne.getText().equals(name))
    		{
    			checkbox.click();  

    		}   		
    	}
        return this;
    }

    /** Coche tous les produits de la liste. */
    public ProduitsPage selectionneTout() {
        checkboxes.forEach(WebElement::click);
        return this;
    }

    /** Clique sur "Calculer" et retourne le total affiché. */
    public String calculeEtRecupereLeTotal() {
        //String before = getTotalText();
        boutonCalculer.click();
        // attend que le total affiché soit recalculé
        //wait.until(d -> !getTotalText().equals(before));
        return recupereLeTexteTotal();
    }

    public String recupereLeTexteTotal() {
        return waitForVisible(affichageTotal).getText().trim();
    }

    /** Extrait le montant numérique de "Total Price: 59.98". */
    public double recupereLeTotal() {
        String text = recupereLeTexteTotal();
        return Double.parseDouble(text.substring(text.lastIndexOf(':') + 1).trim());
    }

	public String recupererMsgResultat() {

		return msgResultat.getText();
	}
}
