# language: pt
Funcionalidade: Login no Advantage Online Shopping

  Contexto:
    Dado que estou na página inicial do Advantage

  Cenário: Login com sucesso
    Quando eu faço login com usuário "testeQaVerso" e senha "Fc230978@"
    Então devo ver o usuário "testeQaVerso" logado
    E devo ver o título "OUR PRODUCTS"

  Cenário: pesquisa produto
    Quando eu pesquiso o produto
    Então devo exibir o produto pesquisado "chromebook"
    E o nome do produto pesquisado deve ser o mesmo da pesquisa "HP CHROMEBOOK 14 G1(ENERGY STAR)"






