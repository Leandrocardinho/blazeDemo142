package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends CommonPage {

    //contrutor 
    public HomePage(WebDriver driver) {
        super(driver);  //driver herdado da CommonPage - super classe
        PageFactory.initElements(driver,this); //inicializa os elementos da página
    }

    // elementos mapeados
    //mapeamento para os combos origem e Destino
    public By byLocal(String local) {                               //byLocal é um seletor dinâmico
        return By.xpath("//option[@value='" + local + "']");
        // toda vez que tem um \" a " vai ser ignorada na primeira vez
        // mas, a " vai ser considerada na segunda vez
        // fica assim na execução: //option[@value='São Paolo']
    }

    @FindBy(css= ".btn-primary")
    WebElement btnFindFlights; //botão Find Flights
    
    // ações com elementos mapeado
    public void acessarHomePage(String url) {
        driver.get("https://www.blazedemo.com");
    }

    public void selecionarOrigemDestino(String byOrigem, String byDestino   ) {
        driver.findElement(byLocal(byOrigem)).click();
        driver.findElement(byLocal(byDestino)).click();
    }

    public void clickFindFlights() {
        btnFindFlights.click();
    }  

   public String lerNomeDaGuia() {
        return driver.getTitle();   // lê o título da página
    }
    
}
