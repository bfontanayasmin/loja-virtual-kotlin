fun main() {

    val produto1 = Produto(
        1,
        "Teclado",
        150.0,
        10
    )

    val produto2 = Produto(
        2,
        "Mouse",
        50.0,
        20
    )

    val cliente1 = Cliente(
        1,
        "Yas",
        300.0
    )

    val loja = Loja()

    loja.produtosDisponiveis.add(produto1)
    loja.produtosDisponiveis.add(produto2)

    loja.listarProdutos()

    val carrinho = CarrinhoDeCompras()

    carrinho.adicionarProduto(produto1, 1)
    carrinho.adicionarProduto(produto2, 2)

    println()

    carrinho.exibirCarrinho()

    println()

    loja.finalizarCompra(cliente1, carrinho)

    println()

    println("Estoque após a compra:")
    produto1.exibirDetalhes()
    produto2.exibirDetalhes()
}