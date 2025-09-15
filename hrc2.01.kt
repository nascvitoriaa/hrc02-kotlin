fun main() {
    print("Informe o primeiro número: ")
    val n1 = readLine()!!.toInt()

    print("Informe o segundo número: ")
    val n2 = readLine()!!.toInt()

    if (n1 > n2) {
        print(" O maior número é:  $n1" )
    } else {
        print("O maior número é:  $n2")
    }
}