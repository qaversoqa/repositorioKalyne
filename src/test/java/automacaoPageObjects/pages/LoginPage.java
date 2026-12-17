package automacaoPageObjects.pages;

import automacaoPageObjects.elements.LoginElements;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {


    WebDriver navegador;
    WebDriverWait espera;


    public LoginPage(WebDriver navegador) {
        this.navegador = navegador;
        this.espera = new WebDriverWait(navegador, Duration.ofSeconds(10));
    }


    public void abrirSite(String url) {
        navegador.get(url);
    }

    public void abrirTelaDeLogin() {
        espera.until(ExpectedConditions.elementToBeClickable(LoginElements.clicarUsuarioInicial)).click();
    }

    public void preencherUsuario(String usuario) {
        espera.until(ExpectedConditions.visibilityOfElementLocated(LoginElements.campoUsuario)).sendKeys(usuario);
    }

    public void preencherSenha(String senha) {
        navegador.findElement(LoginElements.campoSenha).sendKeys(senha);
    }

    public void clicarEmLogar() {
        espera.until(ExpectedConditions.elementToBeClickable(LoginElements.btnLogar)).click();
    }

    public void fazerLogin(String usuario, String senha) {
        abrirTelaDeLogin();
        preencherUsuario(usuario);
        preencherSenha(senha);
        clicarEmLogar();
    }

}
