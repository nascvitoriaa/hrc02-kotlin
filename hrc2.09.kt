fun main() {
    var ano : Int
    var Result: Int

    println("Digite seu ano de nascimento: ")
    ano = readln().toInt()

    if (ano > 2009) {
        Result = 2025 - ano
        println("Sua idade é $Result")
        println("Você ainda não tem idade para votar!")
    }
    else {
        Result = 2025 - ano
        println("Sua idade é $Result")
        println("Vote com responsabilidade!!")
    }
}
