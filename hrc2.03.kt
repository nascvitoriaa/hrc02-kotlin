fun main() {
    print("Informe o valor do primeiro úmero: ")
    var v1 = readLine()!!.toInt()

    print("Informe o valor do segundo número: ")
    var v2 = readLine()!!.toInt()

    print("Informe o valor do terceiro número: ")
    var v3 = readLine()!!.toInt()

    if ( v1 > v2 && v1 > v3 ) {
        print("O maior valor é: $v1")
    }
    if ( v2 > v1 && v2 > v3 ) {
        print("O maior valor é: $v2 ")
    }
    if ( v3 > v1 && v3 > v2 ) {
        print("O maior valor é: $v3")
    }
    
}