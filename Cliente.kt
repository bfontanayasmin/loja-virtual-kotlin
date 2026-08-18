class Cliente(
    val id: Int,
    var nome: String,
    var saldo: Double
) {
    fun adicionarSaldo(valor: Double) {
        saldo += valor
        println("Saldo adicionado com sucesso!")
        println("Novo saldo: R$ $saldo")
    }
}