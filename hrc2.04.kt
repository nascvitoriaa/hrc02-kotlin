fun main() {
    print("Digite o primeiro valor: ")
    val v1 = readLine()!!.toInt()

    print("Digite o segundo valor: ")
    val v2 = readLine()!!.toInt()

    print("Digite o terceiro valor: ")
    val v3 = readLine()!!.toInt()

    var maior1 = 0
    var maior2 = 0

    if (v1 > v2 && v1 > v3){
        maior1 = v1
        if (v2 > v3 ) {
            maior2 = v2
        } else {maior2 = v3}
    }
    else if (v2 > v1 && v2 > v3 ){
        maior1 = v2
        if( v1 > v3) {
            maior2 = v1
        } else {maior2 = v3}
    }
    else { maior1 = v3}
    if (v2 > v1) {
        maior2 = v2
    } else { maior2 = v1 }

    val resultado = maior1 + maior2
    print("A soma dos maiores valores é: $resultado")
    }

