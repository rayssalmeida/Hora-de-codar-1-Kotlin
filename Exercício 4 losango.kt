fun main () {
    print("Informe o valor da diagonal maior: ")
    val diagonalMaior = readln().toDouble()

    print("Informe o valor da diagonal menor: ")
    val diagonalMenor = readln().toDouble()

    val area = (diagonalMaior * diagonalMenor) / 2

    println("A área do Losango é: $area")
}