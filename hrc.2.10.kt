fun main() {
    println("--- PESO IDEAL ---")
    println("Digite o número do seu gênero:")
    println("(1) FEMININO")
    println("(2) MASCULINO")

    val opcao = readLine()?.toIntOrNull()

    println("Digite sua altura:")
    val altura = readLine()?.toDoubleOrNull() ?: 0.0

    val resultado = when (opcao) {
        1 -> (62.1 * altura) - 44.7
        2 -> (72.7 * altura) - 58
        else -> {
            println("Opção inválida.")
            return
        }
    }

    println("O seu peso ideal é $resultado")
}
