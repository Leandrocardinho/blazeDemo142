package stepsPO;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import pages.Base;

public class Hooks {
    Base base; // atributo de base
    
    // construtor
    public Hooks(Base base) {
        this.base = base; // inicializa o atributo de base
    }   

    @Before
    public void iniciarPO(){
        // aqui posso colocar código de configuração antes de cada cenário
        WebDriverManager.chromedriver().setup();
        base.driver = new ChromeDriver(); 
        base.driver.manage().timeouts().implicitlyWait(Duration.ofMillis(50000)); // espera implícita de 30 segundos
        base.driver.manage().window().maximize();    
    }
    
    @After
    public void finalizarPO(){
        // aqui posso colocar código de finalização depois de cada cenário
        base.driver.quit();

    }
    
}
