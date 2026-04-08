fun fizzBuzz(n: Int): String {
    var result = ""
    // TODO: Цикл for (i in 1..n). Всередині використайте when { i % 15 == 0 -> ... }
    for (i in 1..n) {
        // when без аргументів працює як заміна ланцюжку if-else if
        val word = when {
            i % 15 == 0 -> "FizzBuzz"
            i % 3 == 0 -> "Fizz"
            i % 5 == 0 -> "Buzz"
            else -> i.toString()
        }
        result += "$word "
    }
    return result
}