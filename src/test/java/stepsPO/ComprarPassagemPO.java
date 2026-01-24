package stepsPO;


import static org.junit.jupiter.api.Assertions.assertEquals;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.es.Dado;
import io.cucumber.java.it.Quando;
import io.cucumber.java.pt.Entao;
import pages.HomePage;
import pages.ReservePage;
import pages.Base;

public class ComprarPassagemPO {
    //Atributos - Ponto Final
    final WebDriver driver; //Selenium só pode usar e desenvolver
                                  // 1- declarar        
    private HomePage homePage; //Só eu posso usar a Home
    private ReservePage reservePage; //Só eu posso usar a Reserva

    public String origem;
    public String destino;

    //construtor
    public ComprarPassagemPO(Base base) {
        this.driver = base.driver; //Pega o driver do Base

    }

    // ToDo - As anotações Before e After são gerenciadas na classe de Hooks

    @Dado("que acesso o site {string} PO")
    public void que_acesso_o_site_po(String url) { //url vem da feature
        homePage = new HomePage(driver); // 2- instancia a Home Page
        homePage.acessarHomePage(url);  // 3 - usar
        
        //validar se abriu a pagina correta pelo nome da guia
        assertEquals("BlazeDemo",homePage.lerNomeDaGuia());
    
    }
    @Quando("seleciono a {string} e {string} PO")
    public void seleciono_a_e_po(String origem, String destino) {
        this.origem = origem;
        this.destino = destino;
        homePage.selecionarOrigemDestino(origem, destino);

        // ToDO - há um ajuste de sincronismo
        // aguardar 2 segundos

    }
    @Quando("clico no botao Find Flights PO")
    public void clico_no_botao_find_flights_po() {
        homePage.clickFindFlights();
        //instanciar a Reserve Page - chama a pagnina seguinte
        reservePage = new ReservePage(driver);
   
        }
    @Entao("visualiza a lista de voos PO")
    public void visualiza_a_lista_de_voos_po() {
        //validar se abriu a pagina correta pelo nome da guia
        assertEquals("BlazeDemo - reserve",reservePage.lerNomeDaGuia());
        assertEquals("Flights from " + this.origem + " to " + this.destino + ":",reservePage.lerCabecalhoVoos());
        // a frase vai ficar assim: Flights from São Paolo to New York:
    }

}