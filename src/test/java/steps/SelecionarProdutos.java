package steps;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SelecionarProdutos {
    WebDriver driver;
    WebElement produtoAtual;

    @Before
    public void iniciar() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));
        driver.manage().window().maximize();
    }

    @After
    public void finalizar() {
        driver.quit();
    }

    @Given("que acesso o site de compras {string}")
    public void que_acesso_o_site_de_compras(String url) {
        driver.get(url);
    }

    @When("faço login com o usuario {string} e a senha {string}")
    public void faco_login_com_o_usuario_e_a_senha(String usuario, String senha) {
        driver.findElement(By.id("user-name")).sendKeys(usuario);
        driver.findElement(By.id("password")).sendKeys(senha);
        driver.findElement(By.id("login-button")).click();
    }

    @Then("devo visualizar a pagina Products")
    public void devo_visualizar_a_pagina_products() {
        String titulo = driver.findElement(By.className("title")).getText();
        assertEquals("Products", titulo);
    }

    @When("localizo o produto {string} com o preco {string}")
    public void localizo_o_produto_com_o_preco(String produto, String preco) {
        // Encontra produto pelo nome
        produtoAtual= driver.findElement(By.xpath("//div[text()='" + produto + "']/ancestor::div[@class='inventory_item']"));

        String nomeProdutoEncontrado = produtoAtual.findElement(By.className("inventory_item_name")).getText();
        String precoEncontrado = produtoAtual.findElement(By.className("inventory_item_price")).getText();

        assertEquals(produto, nomeProdutoEncontrado);
        assertEquals(preco, precoEncontrado);
    }

    @And("clico no botao Add to cart")
    public void clico_no_botao_add_to_cart() {
        WebElement botao = produtoAtual.findElement(By.xpath(".//button[contains(text(),'Add to cart')]"));
        botao.click();
    }

    @Then("o botao Remove deve ser exibido para o produto")
    public void o_botao_remove_deve_ser_exibido_para_o_produto() {
        WebElement botaoRemove = produtoAtual.findElement(By.xpath(".//button[contains(text(),'Remove')]"));
        assertTrue(botaoRemove.isDisplayed());
    }

    @And("o icone do carrinho deve indicar {int} item adicionado")
    public void o_icone_do_carrinho_deve_indicar_item_adicionado(int quantidade) {
        String contador = driver.findElement(By.className("shopping_cart_badge")).getText();
        assertEquals(String.valueOf(quantidade), contador);
    }

    @When("clico no icone do carrinho")
    public void clico_no_icone_do_carrinho() {
        driver.findElement(By.className("shopping_cart_link")).click();
    }

    @Then("devo ser redirecionado para a pagina Your Cart")
    public void devo_ser_redirecionado_para_a_pagina_your_cart() {
        String titulo = driver.findElement(By.className("title")).getText();
        assertEquals("Your Cart", titulo);
    }

    @And("devo visualizar o {string} com o {string}")
    public void devo_visualizar_o_com_o(String produto, String preco) {
        WebElement itemCarrinho = driver.findElement(By.xpath("//div[text()='" + produto + "']/ancestor::div[@class='cart_item']"));

        String nomeCarrinho = itemCarrinho.findElement(By.className("inventory_item_name")).getText();
        String precoCarrinho = itemCarrinho.findElement(By.className("inventory_item_price")).getText();
        
        assertEquals(produto, nomeCarrinho);
        assertEquals(preco, precoCarrinho);
    }

}