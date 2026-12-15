package automacaoPageObjects.pages;

import automacaoPageObjects.elements.HomeElements;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {


    WebDriver navegador;
    WebDriverWait espera;

    public HomePage(WebDriver navegador) {
        this.navegador = navegador;
        this.espera = new WebDriverWait(navegador, Duration.ofSeconds(10));
    }

    public String obterUsuarioLogado(String usuarioEsperado) {
        espera.until(ExpectedConditions.textToBePresentInElementLocated(HomeElements.usuarioLogin, usuarioEsperado));
        return navegador.findElement(HomeElements.usuarioLogin).getText();
    }

    public String obterTituloHeader() {
        return navegador.findElement(HomeElements.textoTituloHeader).getText();
    }


}
