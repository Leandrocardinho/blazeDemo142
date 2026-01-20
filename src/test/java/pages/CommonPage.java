package pages;

import org.openqa.selenium.WebDriver;

public class CommonPage {

    public WebDriver driver; // obj Selenium WebDriver (bola "controlar quando recebe o passe")
    
    //contrutor- conecta o exterior com o interior da classe
    public CommonPage(WebDriver driver) {
        this.driver = driver;
    }

    // ToDO -  colando funçoes comuns da páginas
    
}
