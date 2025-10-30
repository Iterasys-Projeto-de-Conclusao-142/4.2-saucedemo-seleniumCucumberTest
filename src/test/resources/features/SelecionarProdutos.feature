Feature: Selecionar Produtos
    Selecionar e colocar produtos no carrinho de compras

Scenario Outline: Escolher produtos e adicionar ao carrinho
    Given que acesso o site de compras "https://www.saucedemo.com/"
    When faço login com o usuario "standard_user" e a senha "secret_sauce"
    Then devo visualizar a pagina Products

    When localizo o produto "<produto>" com o preco "<preco>"
    And clico no botao Add to cart
    Then o botao Remove deve ser exibido para o produto
    And o icone do carrinho deve indicar 1 item adicionado

    When clico no icone do carrinho
    Then devo ser redirecionado para a pagina Your Cart
    And devo visualizar o "<produto>" com o "<preco>"

Examples:
    | produto              | preco   |
    | Sauce Labs Backpack  | $29.99  |
    | Sauce Labs Bike Light| $9.99   |

    