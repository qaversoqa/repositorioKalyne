# language: pt
Funcionalidade: Login no Advantage Online Shopping

  Cenário: Login com sucesso
    Dado que estou na página inicial do Advantage
    Quando eu faço login com usuário "testeQaVerso" e senha "Fc230978@"
    Então devo ver o usuário "testeQaVerso" logado
    E devo ver o título "OUR PRODUCTS"
