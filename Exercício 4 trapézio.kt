fun main() {
    print("Informe o valor da base maior: ")
    val baseMaior = readln().toDouble()

    print("Informe o valor da base menor: ")
    val baseMenor = readln().toDouble()

    print("Informe o valor da altura: ")
    val altura = readln().toDouble()

    val area = ((baseMaior + baseMenor) * altura) / 2

    println("A área do trapézio é: $area")
}