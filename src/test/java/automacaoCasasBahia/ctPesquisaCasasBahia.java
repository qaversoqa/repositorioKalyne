package automacaoCasasBahia;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ctPesquisaCasasBahia {

    @Test
    void deveFazerLogin() throws InterruptedException {

        // Abrir o navegador
        // monstra aonde esta o chrome Driver
        System.setProperty("webdriver.chrome.driver" , "driver/chromedriver.exe");
        WebDriver navegador = new ChromeDriver();

        // comando para abrir o site
        navegador.get("https://www.mercadolivre.com.br/");

        // maximazer a tela
        navegador.manage().window().maximize();
        Thread.sleep(5000);

        // maximazer a tela
        navegador.manage().window().maximize();
        Thread.sleep(5000);
        navegador.findElement(By.id("cb1-edit")).sendKeys("tv 50 polegadas");

        navegador.findElement(By.cssSelector("button.nav-search-btn")).click();

        // Aguardar a página carregar
        Thread.sleep(3000);

        // Descer a página
        ((JavascriptExecutor) navegador)
                .executeScript("window.scrollTo(0, 500);");

        Thread.sleep(2000);

        WebDriverWait wait = new WebDriverWait(navegador, Duration.ofSeconds(10)
        );

        WebElement produto = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a.poly-component__title")
                )
        );

        produto.click();

        // fechar navegador
        navegador.quit();





    }







}
