package automacaoPageObjects.steps;

import automacaoPageObjects.pages.PesquisaProdutoPage;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.Quando;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class pesquisaProdutoSteps {

    PesquisaProdutoPage pesquisa;
    // apagar: WebDriver navegador, LoginPage loginPage e HomePage homePage
    // (aqui elas eram variáveis novas e vazias)

    @Quando("eu pesquiso o produto")
    public void eu_pesquiso_o_produto() {
        // CRIA a página usando o navegador aberto no LoginSteps
        pesquisa = new PesquisaProdutoPage(LoginSteps.navegador);
        pesquisa.clicarBtnPesquisa();
    }

    @Então("devo exibir o produto pesquisado {string}")
    public void devo_exibir_o_produto_pesquisado(String pesquisaProduto) throws InterruptedException {
        pesquisa.prencherCampoPesquisa(pesquisaProduto);
        Thread.sleep(7000);
        pesquisa.clicarBtnPesquisa();
    }

    @Então("o nome do produto pesquisado deve ser o mesmo da pesquisa {string}")
    public void o_nome_do_produto_pesquisado_deve_ser_o_mesmo_da_pesquisa(String textoProduto) {
        pesquisa.clicarProtudoPesquisado();
        assertEquals(textoProduto, pesquisa.obterPrudutoPesquisado(textoProduto));
        LoginSteps.navegador.quit();   // usa o MESMO navegador
    }
}