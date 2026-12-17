package automacaoPageObjects.pages;

import automacaoPageObjects.elements.HomeElements;
import automacaoPageObjects.elements.LoginElements;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import automacaoPageObjects.elements.PesquisaElements;

import java.time.Duration;

public class PesquisaProdutoPage {



    WebDriverWait espera;
    WebDriver navegador;

    public PesquisaProdutoPage(WebDriver navegador) {
        this.navegador = navegador;
        this.espera = new WebDriverWait(navegador, Duration.ofSeconds(10));
    }

    public void clicarBtnPesquisa() {
        espera.until(ExpectedConditions.elementToBeClickable(PesquisaElements.btnPesquisa)).click();
    }

    public void prencherCampoPesquisa(String pesquisaProtudo) {
        espera.until(ExpectedConditions.elementToBeClickable(PesquisaElements.campoPesquisa)).sendKeys(pesquisaProtudo);
    }


    public void clicarProtudoPesquisado() {
        espera.until(ExpectedConditions.elementToBeClickable(PesquisaElements.protudoPesquisado)).click();
    }

    public String obterPrudutoPesquisado(String textoProduto) {
        espera.until(ExpectedConditions.textToBePresentInElementLocated(PesquisaElements.textoProtudoPesquisado, textoProduto));
        return navegador.findElement(PesquisaElements.textoProtudoPesquisado).getText();
    }









}
