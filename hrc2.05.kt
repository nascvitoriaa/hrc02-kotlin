fun main() {
  print("Digite o primeiro número: ")
    val n1: Int = readLine()!!.toInt()

    print("Digite o segundo número: ")
    val n2: Int = readLine()!!.toInt()

    print("Digite o terceiro número: ")
    val n3: Int = readLine()!!.toInt()

    print("Digite o quarto número: ")
    val n4: Int = readLine()!!.toInt()

    print("Digite o quinto número: ")
    val n5: Int = readLine()!!.toInt()

    print("Digite o sexto número: ")
    val n6: Int = readLine()!!.toInt()

    val exibir = ("Os números digitados foram:  $n1  $n2  $n3  $n4  $n5  $n6")
    val resultado = ((n1 + n2 + n3 + n4 + n5 + n6) /6)
    val exibicao = ("A média dos números é:  $resultado" )

    println(exibir)
    println(exibicao)




}