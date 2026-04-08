class BankAccount {
    var balance: Int = 0
    // TODO: Напишіть кастомний set(value) { ... } з використанням field
    set(value) {
        // Перевіряємо, чи нове значення валідне
        if (value >= 0.0) {
            field = value // Оновлюємо реальне значення в пам'яті
        }
        // Якщо value < 0, ми просто нічого не робимо, зберігаючи старий field
    }
}