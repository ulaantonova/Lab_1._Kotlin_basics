val Float.sp: String
    get() = "${this}sp"

fun main() {
    val fontSize = 24.5f.sp
    println(fontSize) // Виведе: 24.5sp
}
// TODO: Оголосіть val Float.sp: String та реалізуйте get()