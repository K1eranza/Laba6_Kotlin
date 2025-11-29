package characters

import world.Quest

fun main() {
    val naruto = Hero(
        name = "Наруто",
        gender = "мужской",
        role = "Шинооби",
        level = 5,
        element = "Ветер",
        hp = 150,
        mp = 200
    )
    naruto.showStats()

    val kakashi = Hero(
        name = "Какаши",
        gender = "мужской",
        role = "Шинооби",
        level = 15,
        element = "Молния",
        hp = 250,
        mp = 300
    )
    kakashi.showStats()

    val orochimaru = Enemy(name = "Орочимару", hp = 350, element = "Ветер")
    naruto.castSpellOn(enemy = orochimaru, spellName = "Расенган", damage = 30)
    naruto.duel(opponent = kakashi)


    val hero1 = Hero(name = "Артур", gender = "мужской", role = "Рыцарь", level = 1, element = "Огонь", hp = 100, mp = 50)
    println("Герой жив? ${hero1.isAlive()}")

    val hero2 = Hero(name = "Артур", gender = "мужской", role = "Рыцарь", level = 1, element = "Огонь", hp = 0, mp = 50)
    println("Герой жив? ${hero2.isAlive()}")


    val hero = Hero(name = "Артур", gender = "мужской", role = "Рыцарь", level = 4, element = "Огонь", hp = 100, mp = 50)
    val easyQuest = Quest(title = "Сбор трав", duration = 2, reward = 100, difficulty = "Лёгкий")
    val hardQuest = Quest(title = "Охота на дракона", duration = 10, reward = 1000, difficulty = "Сложный")

    hero.canAcceptQuest(easyQuest)
    hero.canAcceptQuest(hardQuest)


    val enemy1 = Enemy(name = "Гоблин", hp = 30, element = "Земля")
    println("Уровень угрозы: ${enemy1.getThreatLevel()}")

    val enemy2 = Enemy(name = "Орк", hp = 100, element = "Огонь")
    println("Уровень угрозы: ${enemy2.getThreatLevel()}")

    val enemy3 = Enemy(name = "Дракон", hp = 200, element = "Огонь")
    println("Уровень угрозы: ${enemy3.getThreatLevel()}")

    val zombie = Enemy(name = "Зомби", hp = -100, element = "Тьма")
    println("Уровень угрозы: ${zombie.getThreatLevel()}")

    println("Сила врага: ${enemy3.calculatePower()}")
}