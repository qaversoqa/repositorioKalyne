package automacaoPageObjects.steps;

import automacaoPageObjects.pages.HomePage;
import automacaoPageObjects.pages.LoginPage;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.Quando;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginSteps {

    public static WebDriver navegador;   // antes: WebDriver navegador;
    LoginPage loginPage;
    HomePage homePage;

    @Dado("que estou na página inicial do Advantage")
    public void que_estou_na_página_inicial_do_advantage() {
        // 1. abre o navegador
        System.setProperty("webdriver.chrome.driver", "driver/chromedriver");
        navegador = new ChromeDriver();
        navegador.manage().window().maximize();

        // 2. cria as páginas passando o navegador (ESTAVA FALTANDO)
        loginPage = new LoginPage(navegador);
        homePage  = new HomePage(navegador);

        // 3. agora sim usa a página
        loginPage.abrirSite("https://www.advantageonlineshopping.com/#/");
    }

    @Quando("eu faço login com usuário {string} e senha {string}")
    public void eu_faço_login_com_usuário_e_senha(String usuario, String senha) {
        loginPage.fazerLogin(usuario, senha);
    }

    @Então("devo ver o usuário {string} logado")
    public void devo_ver_o_usuário_logado(String usuarioEsperado) {
        assertEquals(usuarioEsperado, homePage.obterUsuarioLogado(usuarioEsperado));
    }

    @Então("devo ver o título {string}")
    public void devo_ver_o_título(String tituloEsperado) {
        assertEquals(tituloEsperado, homePage.obterTituloHeader());

        // último passo: fecha o navegador
        navegador.quit();
    }
}
