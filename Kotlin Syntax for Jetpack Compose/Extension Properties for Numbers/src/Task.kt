val Int.dp: String
    get() = "${this}dp"

fun main() {
    val width = 16.dp // Працює!
    println(width) // Виведе: 16dp
}
// TODO: Оголосіть val Int.dp: String та реалізуйте get() = "${this}dp"