import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ctPesquisaCasasBahia {

    @Test
    void deveFazerLogin() throws InterruptedException {



        // Abrir o navegador
        // monstra aonde esta o chrome Driver
        System.setProperty("webdriver.chrome.driver" , "driver/chromedriver.exe");
        WebDriver navegador = new ChromeDriver();

        // comando para abrir o site
        navegador.get("https://www.casasbahia.com.br/");

        // maximazer a tela
        navegador.manage().window().maximize();
        Thread.sleep(5000);
        navegador.findElement(By.id("search-input")).sendKeys("iphone duo");

        navegador.findElement(By.id("<button class=\"search__button\" aria-label=\"Buscar\" type=\"submit\" style=\"width:30px;height:30px;display:flex;align-items:center;justify-content:center\" data-qa=\"header-search-submit\"><svg viewBox=\"0 0 18 18\" focusable=\"false\" size=\"18\" aria-hidden=\"true\" class=\"css-17vadh1\"><path d=\"M6.52 12.616c-1.708 0-3.154-.592-4.338-1.777S.404 8.208.404 6.5.997 3.346 2.181 2.162 4.812.385 6.52.385s3.154.592 4.338 1.777 1.777 2.631 1.777 4.338c0 .714-.12 1.396-.36 2.046a5.72 5.72 0 0 1-.96 1.696l5.754 5.754c.139.138.209.313.212.522s-.068.387-.212.532-.321.217-.527.217-.382-.072-.527-.217l-5.754-5.754c-.5.413-1.075.736-1.725.969s-1.322.35-2.017.35zm0-1.5c1.288 0 2.38-.447 3.274-1.341s1.341-1.986 1.341-3.274-.447-2.38-1.341-3.274S7.808 1.885 6.52 1.885s-2.38.447-3.274 1.341S1.904 5.212 1.904 6.5s.447 2.38 1.341 3.274 1.986 1.341 3.274 1.341z\" fill=\"currentColor\"></path></svg></button>")).click();

       // ((JavascriptExecutor) navegador).executeScript("window.scrollBy(0, 500);");   // desce 500px
        //((JavascriptExecutor) navegador).executeScript("window.scrollBy(0, -500);");  // sobe 500px

       // navegador.findElement(By.name("submit.addToCart")).click();
        //Thread.sleep(20000);
       // ((JavascriptExecutor) navegador).executeScript("window.scrollBy(0, -500);");  // sobe 500px
        navegador.findElement(By.xpath("//*[@id=\"nav-cart\"]")).click();

        // fechar navegador
       // navegador.quit();








    }

}
