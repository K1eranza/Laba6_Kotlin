package world

fun main() {
    val quest = Quest(
        title = "Побег из замка",
        duration = 5,
        reward = 700,
        difficulty = "Сложный"
    )
    println("Квест сложный? ${quest.isHard()}")


    val contract1 = Contract(
        clientName = "Торговец Грам",
        taskDescription = "Сопровождение каравана",
        reward = 1500,
        isUrgent = true
    )
    contract1.printContractInfo()

    println()

    val contract2 = Contract(
        clientName = "Безымянный",
        taskDescription = "Уничтожить крыс в подвале",
        reward = 100
    )
    contract2.printContractInfo()


    val quest1 = Quest(title = "Охота", duration = 2, reward = 300, difficulty = "Средний")
    println("Золото в час: ${quest1.goldPerHour()}") // 150

    val quest2 = Quest(title = "Рыбалка", duration = 0, reward = 500, difficulty = "Лёгкий")
    println("Золото в час: ${quest2.goldPerHour()}") // 0
}