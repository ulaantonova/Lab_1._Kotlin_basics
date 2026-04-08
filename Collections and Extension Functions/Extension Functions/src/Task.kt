fun String.removeSpaces() = this.replace(" ", "")

fun main() {
    val input = "Антонова Юлія"


    val result = input.removeSpaces()

    println(result)
}
// TODO: Оголосіть fun String.removeSpaces(): String