import kotlin.math.PI
import kotlin.math.pow

fun main() {
    print("Informe o valor do raio: ")
    val raio = readln().toDouble()

    val area = PI * raio.pow(2)

    val areaFormatada = "%.2f".format(area)

    println("A área do circulo é: $areaFormatada")
}