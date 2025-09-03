fun main() {
    print("Informe o valor da base: ")
    val base = readln().toDouble()

    print("Informe o valor da altura: ")
    val altura = readln().toDouble()

    val area = (base * altura) / 2

    println("O valor da área do triângulo é: $area")
}