class Produto(
    val id: Int,
    var nome: String,
    var preco: Double,
    var estoque: Int
) {
    fun exibirDetalhes() {
        println("ID: $id")
        println("Produto: $nome")
        println("Preço: R$ $preco")
        println("Estoque: $estoque")
    }
}