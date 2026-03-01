fun printNumberType(number: Int) {
    if (number >= 0) {
        println("Число $number положительное")
    } else {
        println("Число $number отрицательное")
    }
}

fun main() {
    printNumberType(7)  // Положительное
    printNumberType(-3) // Отрицательное
    printNumberType(0)  // Положительное (неотрицательное)
}