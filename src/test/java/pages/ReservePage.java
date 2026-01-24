package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ReservePage extends CommonPage {
    
    // contrutor 
    public ReservePage(WebDriver driver){
        super(driver);  // driver herdado da CommonPage - super classe
        PageFactory.initElements(driver,this); // inicializa os elementos da página
    }
    
    // elementos mapeado
    @FindBy(css= "h3")
    WebElement flightsHeader; // cabeçalho dos voos disponíveis
  
    // ações com elementos mapeados
    public String lerCabecalhoVoos() {
        return flightsHeader.getText();
    }

    public String lerNomeDaGuia() {
        String nomePagina = driver.getTitle(); // lê o título da página
        return nomePagina;
    }

}
