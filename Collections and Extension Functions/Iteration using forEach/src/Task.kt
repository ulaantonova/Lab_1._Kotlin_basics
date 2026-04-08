fun processNames(names: List<String>): String {
    var result = ""
    names.forEach {
        // 'it' посилається на поточне ім'я у списку
        result += it + ", "
    }
    return result
}