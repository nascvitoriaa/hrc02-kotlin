fun main() {
    print("Digite o 1º número: ")
    val n1: Int = readLine()!!.toInt()

    print("Digite o 2º número: ")
    val n2: Int = readLine()!!.toInt()

    print("Digite o 3º número: ")
    val n3: Int = readLine()!!.toInt()

    print("Digite o 4º número: ")
    val n4: Int = readLine()!!.toInt()

    val maiorNumero: Int

    if (n1 >= n2 && n1 >= n3 && n1 >= n4) {
        maiorNumero = n1
    } else if (n2 >= n1 && n2 >= n3 && n2 >= n4) {
        maiorNumero = n2
    } else if (n3 >= n1 && n3 >= n2 && n3 >= n4) {
        maiorNumero = n3
    } else {
        maiorNumero = n4
    }

    println(" O primeiro número é: $n1")
    println(" O último número é: $n4")
    println(" O maior número é: $maiorNumero")
}