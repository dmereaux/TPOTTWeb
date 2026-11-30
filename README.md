# TPOTTWeb — Tests Selenium WebDriver (Page Objects, JUnit 5)

Tests de bout en bout du site déployé sur `http://localhost:8080/TPOTT2026-1.0-SNAPSHOT`.

## Lancer les tests

```bash
mvn test                                   # navigateur visible
mvn test -Dtpott.headless=true             # sans fenêtre navigateur
mvn test -Dtpott.baseurl=http://localhost:8080/TPOTT2026-1.0-SNAPSHOT   # autre URL
```

Chrome est détecté automatiquement par Selenium Manager (pas besoin de chromedriver).
L'application doit être démarrée sur Tomcat avant de lancer les tests.

## Structure

```
src/test/java/tpott/
├── WebDriverExtension.java      # extension JUnit 5 : cycle de vie du driver
├── HomePageTest.java            # exemples de tests sur la page home
├── ItemPageTest.java            # exemples de tests sur la recherche (item)
├── ProduitsPageTest.java        # exemples de tests sur la page produits
└── pages/
    ├── BasePage.java            # driver + attentes communes + initElements (PageFactory)
    ├── HomePage.java            # /home : recherche + bouton Liste Produits
    ├── ItemPage.java            # résultat de recherche : table #table
    └── ProduitsPage.java        # table #clothingCheckbox, calcul du total
```
# TPOTTWeb
