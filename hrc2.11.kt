fun main() {
    var n1: Int
    var n2: Int
    var result: Int
    var opcao: Int

    println("---- CALCULADORA ----")
    println("Selecione a operação matemática:")
    println("(1) Adição")
    println("(2) Subtração")
    println("(3) Multiplicação")
    println("(4) Divisão")
    opcao = readLine()!!.toInt()

    println("Opção escolhida: $opcao")
    println("Digite um número:")
    n1 = readLine()!!.toInt()
    println("Digite outro número:")
    n2 = readLine()!!.toInt()

    if (opcao == 1) {
        result = n1 + n2
        println("A soma de seus números é igual a: $result")
    } else if (opcao == 2) {
        result = n1 - n2
        println("A subtração de seus números é igual a: $result")
    } else if (opcao == 3) {
        result = n1 * n2
        println("A multiplicação de seus números é igual a: $result")
    } else {
        result = n1 / n2
        println("A divisão de seus números é igual a: $result")
    }
}
