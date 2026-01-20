package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends CommonPage {

    //contrutor 
    public HomePage(WebDriver driver) {
        super(driver);  //driver herdado da CommonPage - super classe
        PageFactory.initElements(driver,this); //inicializa os elementos da página
    }

    // elementos mapeados
    

    // ações com elementos mapeados
    
    
}
