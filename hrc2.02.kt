fun main() {
    print(" Informe um valor: ")
    val valor = readLine()!!.toInt()

    if (valor > 0 ) {
        print(" O número é positivo.")
    }

    if ( valor < 0 ) {
        print("O número é negativo. ")
    }

    if (valor == 0) {
        print("O número é 0")
    }
}