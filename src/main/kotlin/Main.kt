import kotlin.random.Random

fun getComputerChoice(): Int {
    return Random.nextInt(1, 4)   // 1..3
}

fun getPlayerChoice(): Int {
    while (true) {
        print("Ваш выбор (1 — Камень, 2 — Ножницы, 3 — Бумага): ")
        val n = readLine()?.toIntOrNull()
        if (n != null && n in 1..3) return n
        println("Некорректный ввод. Введите 1, 2 или 3.")
    }
}

fun choiceToText(choice: Int): String {
    return when (choice) {
        1 -> "Камень"
        2 -> "Ножницы"
        3 -> "Бумага"
        else -> "???"
    }
}

fun decideWinner(player: Int, computer: Int): Int {
    if (player == computer) return 0

    return if (
        (player == 3 && computer == 1) || // Бумага > Камень
        (player == 1 && computer == 2) || // Камень > Ножницы
        (player == 2 && computer == 3)    // Ножницы > Бумага
    ) 1 else -1
}

fun task1() {
    println("\nИгра: Камень — Ножницы — Бумага\n")

    while (true) {
        val player = getPlayerChoice()
        val computer = getComputerChoice()

        println("Вы выбрали: ${choiceToText(player)}")
        println("Компьютер выбрал: ${choiceToText(computer)}")

        when (decideWinner(player, computer)) {
            1 -> { println("Вы победили!\n"); return }
            -1 -> { println("Компьютер выиграл.\n"); return }
            0 -> println("Ничья, играем снова...\n")
        }
    }
}



val alphabet = listOf(
    'А','Б','В','Г','Д','Е','Ж','З','И','Й','К','Л','М','Н','О','П',
    'Р','С','Т','У','Ф','Х','Ц','Ч','Ш','Щ','Ъ','Ы','Ь','Э','Ю','Я',' '
)

val ranges = listOf(
    0..68, 69..81, 82..119, 120..133, 134..157, 158..228, 229..235,
    236..251, 252..315, 316..325, 326..354, 355..393, 394..420,
    421..477, 478..571, 572..597, 598..639, 640..685, 686..739,
    740..762, 763..765, 766..773, 774..778, 779..790, 791..796,
    797..800, 801..801, 802..816, 817..829, 830..831, 832..836,
    837..853, 854..999
)

fun encodeChar(ch: Char): String {
    val index = alphabet.indexOf(ch)
    if (index == -1) error("Недопустимый символ: $ch")
    val r = ranges[index]
    val num = Random.nextInt(r.first, r.last + 1)
    return num.toString().padStart(3, '0')
}

fun encrypt(text: String): String {
    val sb = StringBuilder()
    for (ch in text.uppercase()) {
        sb.append(encodeChar(ch)).append(" ")
    }
    return sb.toString().trim()
}

fun decodeNum(num: Int): Char {
    for (i in ranges.indices) {
        if (num in ranges[i]) return alphabet[i]
    }
    error("Число $num не попало в диапазон")
}

fun decrypt(encoded: String): String {
    val parts = encoded.trim().split(" ")
    val sb = StringBuilder()
    for (p in parts) sb.append(decodeNum(p.toInt()))
    return sb.toString()
}

fun printTable() {
    for (i in alphabet.indices) {
        val r = ranges[i]
        print("${alphabet[i]}: ")
        for (n in r) print(n.toString().padStart(3, '0') + " ")
        println()
    }
}

fun task2() {
    println("Введите сообщение (русские буквы + пробел):")
    val text = readLine()!!.trim()

    println("\nИсходное сообщение:")
    println(text)

    val enc = encrypt(text)
    println("\nЗашифрованное сообщение:")
    println(enc)

    println("\nДешифровка для проверки:")
    println(decrypt(enc))

    println("\nШифровальная таблица:")
    printTable()
}

//  М Е Н Ю

fun main() {
    while (true) {
        println("========== МЕНЮ ==========")
        println("1 — Камень / Ножницы / Бумага")
        println("2 — Шифрование / Дешифрование")
        println("0 — Выход")
        print("Ваш выбор: ")

        when (readLine()!!.trim()) {
            "1" -> task1()
            "2" -> task2()
            "0" -> {
                println("Выход...")
                return
            }
            else -> println("Некорректный ввод!\n")
        }
    }
}
