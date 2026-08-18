class CarrinhoDeCompras {

    val produtos = mutableListOf<Produto>()

    fun adicionarProduto(produto: Produto, quantidade: Int) {

        if (quantidade <= 0) {
            println("Quantidade inválida.")
            return
        }

        var quantidadeNoCarrinho = 0

        for (item in produtos) {
            if (item.id == produto.id) {
                quantidadeNoCarrinho++
            }
        }

        if (quantidadeNoCarrinho + quantidade <= produto.estoque) {

            var contador = 0

            while (contador < quantidade) {
                produtos.add(produto)
                contador++
            }

            println("$quantidade unidade(s) de ${produto.nome} adicionada(s) ao carrinho.")

        } else {
            println("Estoque insuficiente para ${produto.nome}.")
        }
    }

    fun removerProduto(produto: Produto) {
        produtos.remove(produto)
        println("${produto.nome} removido do carrinho.")
    }

    fun exibirCarrinho() {
        println("Carrinho de compras:")

        for (produto in produtos) {
            println("${produto.nome} - R$ ${produto.preco}")
        }

        println("Total: R$ ${calcularTotal()}")
    }

    fun calcularTotal(): Double {
        var total = 0.0

        for (produto in produtos) {
            total += produto.preco
        }

        return total
    }
}