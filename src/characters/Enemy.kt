package characters

class Enemy(
    val name: String,
    val hp: Int,
    val element: String,
    val aggressionLevel: Int = 2
) {
    fun isStrong(): Boolean {
        return hp > 100
    }

    fun getThreatLevel(): String {
        if (hp < 0) {
            return "Некорректное здоровье"
        }
        return when {
            hp <= 50 -> "Низкий"
            hp <= 150 -> "Средний"
            else -> "Высокий"
        }
    }

    fun calculatePower(): Int {
        return hp * aggressionLevel
    }
}