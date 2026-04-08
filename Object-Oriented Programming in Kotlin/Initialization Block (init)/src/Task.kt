class Product(val price: Double) {
    // TODO: Додайте блок init { ... }, який викидає IllegalArgumentException, якщо price < 0
    init {
        // Перевірка вхідних даних при ініціалізації
        if (price < 0.0) {
            throw IllegalArgumentException("Price cannot be negative")
        }
    }
}