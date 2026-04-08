fun requireValidString(text: String?): String {
    return text ?: throw IllegalArgumentException("Input text cannot be null")
}