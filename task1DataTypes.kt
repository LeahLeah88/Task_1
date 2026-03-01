fun main() {
    // 1. Создание переменных всех пройденных типов данных
    val byteVar: Byte = 127
    val shortVar: Short = 32000
    val intVar: Int = 2147483647
    val longVar: Long = 9223372036854775807L
    val floatVar: Float = 3.14f
    val doubleVar: Double = 2.718281828459045
    val charVar: Char = 'A'
    val stringVar: String = "Hello, Kotlin!"
    val booleanVar: Boolean = true
    val arrayVar: Array<Int> = arrayOf(1, 2, 3, 4, 5)
    val listVar: List<String> = listOf("Kotlin", "Java", "Python")
    
    // Вывод значений (опционально)
    println("Byte: $byteVar")
    println("String: $stringVar")
    println("List: $listVar")
}