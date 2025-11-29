package characters

import world.Quest
import magic.Spell

class Hero(
    val name: String,
    val gender: String,
    val role: String,
    val level: Int,
    val element: String,
    val hp: Int,
    val mp: Int
) {
    fun showStats() {
        println("=== Статистика героя ===")
        println("Имя: $name")
        println("Пол: $gender")
        println("Роль: $role")
        println("Уровень: $level")
        println("Элемент: $element")
        println("HP: $hp")
        println("MP: $mp")
    }

    fun isAlive(): Boolean {
        return hp > 0
    }

    fun castSpellOn(enemy: Enemy, spellName: String, damage: Int) {
        println("$name применяет $spellName на ${enemy.name} и наносит $damage урона!")
    }

    fun duel(opponent: Hero) {
        println("$name начинает дуэль с ${opponent.name}!")
    }

    fun canAcceptQuest(quest: Quest): Boolean {
        val canAccept = when (quest.difficulty.lowercase()) {
            "лёгкий" -> level >= 1
            "средний" -> level >= 3
            "сложный" -> level >= 5
            else -> false
        }

        if (canAccept) {
            println("$name может принять квест «${quest.title}»!")
        } else {
            println("$name не может принять квест «${quest.title}». Требуется более высокий уровень.")
        }

        return canAccept
    }

    fun canCast(spell: Spell): Boolean {
        val nameLengthCondition = spell.name.length <= level * 2
        val sizeCondition = spell.width <= 5 && spell.height <= 5
        return nameLengthCondition && sizeCondition
    }
}