package world

class Quest(
    val title: String,
    val duration: Int,
    val reward: Int,
    val difficulty: String
) {
    fun printInfo() {
        println("Квест: $title")
        println("Длительность: $duration часов")
        println("Награда: $reward монет")
        println("Сложность: $difficulty")
    }

    fun isHard(): Boolean {
        return difficulty.lowercase() == "сложный"
    }

    fun goldPerHour(): Int {
        if (duration == 0) return 0
        return reward / duration
    }
}