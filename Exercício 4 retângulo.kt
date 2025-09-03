fun main() {
    println("--- Cálculo do Retângulo ---")

    print("Informe o valor do base: ")
    val base = readln().toDouble()

    print("Informe o valor da altura: ")
    val altura = readln().toDouble()

    val area = base * altura

    println("A área do retângulo é: $area")
}