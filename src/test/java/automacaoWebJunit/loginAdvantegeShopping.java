package automacaoWebJunit;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class loginAdvantegeShopping {

    private final By clicarUsuarioInicial = By.id("menuUser");
    private final By campoUsuario = By.name("username");
    private final By campoSenha = By.name("password");
    private final By btnLogar = By.id("sign_in_btn");
    private final By carregando = By.cssSelector("div.loader");

    private final String url =
            "https://www.advantageonlineshopping.com/#/";
    private final String usuario = "testeQaVerso";
    private final String senha = "Fc230978@";

    private WebDriver navegador;
    private WebDriverWait espera;

    @BeforeEach
    void abrirNavegador() {
        System.setProperty("webdriver.chrome.driver", "driver/chromedriver");

        navegador = new ChromeDriver();
        navegador.manage().window().maximize();
        navegador.get(url);

        espera = new WebDriverWait(navegador, Duration.ofSeconds(10));
    }

    @AfterEach
    void fecharNavegador() {
        if (navegador != null) {
            navegador.quit();
        }
    }

    private void clicarNoUsuarioInicial() {
        espera.until(ExpectedConditions.elementToBeClickable(clicarUsuarioInicial)).click();
    }

    private void preencherUsuario(String usuario) {
        espera.until(ExpectedConditions.visibilityOfElementLocated(campoUsuario)).sendKeys(usuario);
    }

    private void preencherSenha(String senha) {
        espera.until(ExpectedConditions.visibilityOfElementLocated(campoSenha)).sendKeys(senha);
    }

    private void aguardarCarregamento() {
        espera.until(ExpectedConditions.invisibilityOfElementLocated(carregando));
    }

    private void clicarNoBotaoDeLogin() {
        espera.until(ExpectedConditions.elementToBeClickable(btnLogar)).click();
    }

    private void fazerLogin(String usuario, String senha) {
        clicarNoUsuarioInicial();
        preencherUsuario(usuario);
        preencherSenha(senha);
        aguardarCarregamento();
        clicarNoBotaoDeLogin();
    }

    @Test
    @DisplayName("Fazendo login do usuário")
    void fazerLoginDoUsuario() {
        fazerLogin(usuario, senha);
    }
}