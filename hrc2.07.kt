fun main() {
    var soma = 0
    var numeros = " "

    print("Digite o primeiro número: ")
    val n1 = readLine()!!.toInt()
    if (n1 < 72){
        soma = soma + n1
    }
    numeros = numeros + n1 + " "

    print("Digite o segundo número: " )
    val n2 = readLine()!!.toInt()
    if (n2 < 72){
        soma = soma + n2
    }
    numeros = numeros + n2 + " "

    print("Digite o terceiro número: ")
    val n3 = readLine()!!.toInt()
    if (n3 < 72){
        soma = soma + n3
    }
    numeros = numeros + n3 + " "

    print("Digite o quarto número: " )
    val n4 = readLine()!!.toInt()
    if (n4 < 72){
        soma = soma + n4
    }
    numeros = numeros + n4 + " "

    print("Digite o quinto número: ")
    val n5 = readLine()!!.toInt()
    if (n5 < 72){
        soma = soma + n5
    }
    numeros = numeros + n5 + " "

    print("Digite o sexto número: " )
    val n6 = readLine()!!.toInt()
    if (n6 < 72){
        soma = soma + n6
    }
    numeros = numeros + n6 + " "

    println("---------------------------------")
    println("Números digitados:  $numeros" )
    println("A soma dos números menores que 72 é:  $soma ")

}