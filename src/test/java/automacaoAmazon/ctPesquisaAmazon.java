package automacaoAmazon;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ctPesquisaAmazon {

    @Test
    void deveFazerLogin() throws InterruptedException {



        // Abrir o navegador
        // monstra aonde esta o chrome Driver
        System.setProperty("webdriver.chrome.driver" , "driver/chromedriver.exe");
        WebDriver navegador = new ChromeDriver();

        // comando para abrir o site
        navegador.get("https://www.amazon.com.br/?&tag=hydrbrabk-20&ref=pd_sl_7rwd1q78df_e&adgrpid=155790195778&hvpone=&hvptwo=&hvadid=677606588104&hvpos=&hvnetw=g&hvrand=15394645663711925685&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9226433&hvtargid=kwd-10573980&hvcampaign=20678873258&hydadcr=26346_11691057&mcid=b0b1e97acb143b58930b24716c21b623&hvocijid=15394645663711925685--&hvexpln=nav");

        // maximazer a tela
        navegador.manage().window().maximize();
        Thread.sleep(5000);
        navegador.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone duo");

        navegador.findElement(By.id("nav-search-submit-button")).click();

        ((JavascriptExecutor) navegador).executeScript("window.scrollBy(0, 500);");   // desce 500px
        //((JavascriptExecutor) navegador).executeScript("window.scrollBy(0, -500);");  // sobe 500px

        navegador.findElement(By.name("submit.addToCart")).click();
        //Thread.sleep(20000);
        ((JavascriptExecutor) navegador).executeScript("window.scrollBy(0, -500);");  // sobe 500px
        navegador.findElement(By.xpath("//*[@id=\"nav-cart\"]")).click();

        // fechar navegador
        navegador.quit();











    }


}
