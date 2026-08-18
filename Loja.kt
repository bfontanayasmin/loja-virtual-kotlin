class Loja {

    val produtosDisponiveis = mutableListOf<Produto>()

    fun listarProdutos() {
        println("Produtos disponíveis:")

        for (produto in produtosDisponiveis) {
            produto.exibirDetalhes()
            println()
        }
    }

    fun finalizarCompra(cliente: Cliente, carrinho: CarrinhoDeCompras) {

        val total = carrinho.calcularTotal()

        if (cliente.saldo >= total) {

            cliente.saldo -= total

            for (produto in carrinho.produtos) {
                produto.estoque--
            }

            println("Compra finalizada com sucesso!")
            println("Total da compra: R$ $total")
            println("Saldo restante: R$ ${cliente.saldo}")

        } else {
            println("Saldo insuficiente. Compra cancelada.")
        }
    }
}