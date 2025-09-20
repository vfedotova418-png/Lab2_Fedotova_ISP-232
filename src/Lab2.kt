fun main() {
    print("Введите первое число: ")
    val number1 = readln().toInt()
    print("Введите второе число: ")
    val number2 = readln().toInt()

    if (number1 > number2) {
        println("Первое число больше")
    } else {
        println("Второе число больше")
    }

    val max = if (number1 > number2) number1 else number2
    println("Максимальное число - $max")

    val age = readln().toInt()
    val status = if (age >= 18) "Взрослый" else "Ребёнок"
    println(status)

    print("Введите урон: ")
    val damage = readln().toInt()
    print("Щит активен? (введите да или нет): ")
    val shieldActive =
        if (readln() == "да") println("Полученный урон: ${damage / 2}") else println("Полученный урон: $damage")

    print("Введите ваш уровень: ")
    val level = readln().toInt()
    print("У вас есть VIP-статус? (true/false): ")
    val hasVIP = readln().toBoolean()
    if ((level >= 30 && hasVIP) || level >= 50) {
        println("Доступ разрешён!")
    } else {
        println("Доступ запрещён!")
    }
}