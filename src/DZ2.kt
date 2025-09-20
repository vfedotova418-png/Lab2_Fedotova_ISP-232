fun main() {
    //Задание 1
    println("Задание 1")
    print("Введите ваш уровень: ")
    val level = readln().toInt()
    if (level in 1..9) {
        println("Новичок! Вы получаете +10 HP.")
    } else if (level in 10..49) {
        println("Опятный! Вы получаете +30 HP.")
    } else {
        println("Легенда! Вы получаете +100 HP.")
    }

    //Задание 2
    println()
    println("Задание 2")
    print("Введите ваш возраст: ")
    val age = readln().toInt()
    if (age < 12) {
        println("Вы ребёнок")
    } else if (age in 12..17) {
        println("Вы подросток")
    } else if (age > 17) {
        println("Вы взрослый")
    }

    //Задание 3
    println()
    println("Задание 3")
    print("Введите число от 1 до 100: ")
    val number = readln().toInt()
    if (number in 10..50) {
        println("Число входит в диапозон от 10 до 50")
    }

    //Задание 4
    println()
    println("Задание 4")
    val ch: Char = readln().first()
    var str = ""
    when (ch) {
        in '0'..'9' -> str = "цифра"
        in 'a'..'z' -> str = "буква латинского алфавита"
        ' ' -> str = "пробел"
        else -> str = "cпецсимвол"
    }
    println("Это $str")

    //Задание 5
    println()
    println("Задание 5")
    var i = 1
    repeat(10) {
        println("5 x $i = ${5 * i}")
        i++
    }

    //Задание 6
    println()
    println("Задание 6")
    val films = listOf("Saw", "The Shinning", "The Boy", "Black Christmas", "The Godfather")
    for (film in films) {
        println("$film, длина равна ${film.length}")
    }

    //Задание 7
    println()
    println("Задание 7")
    print("Введите ваше имя: ")
    val name = readln()
    print("Введите ваш возраст: ")
    val age1 = readln()
    print("Введите ваш любимый цвет: ")
    val color = readln()
    println("Привет, $name! Тебе $age1 год/лет, и ты любишь $color.")
}

