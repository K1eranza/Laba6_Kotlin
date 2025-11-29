package magic

fun main() {
    val fireWall = Spell(
        name = "Огненная Стена",
        width = 5,
        height = 3,
        symbol = "\uD83D\uDD25"
    )
    fireWall.cast()

    val iceSheet = Spell(
        name = "Ледяной щит",
        size = 4,
        symbol = "\u2744\uFE0F"
    )
    iceSheet.cast()

    val spell = Spell()
    spell.cast()

    println("Площадь огненной стены: ${fireWall.area()}")
    println("Площадь ледяного щита: ${iceSheet.area()}")
    println("Площадь пустого заклинания: ${spell.area()}")

    println(fireWall.description())
    println(iceSheet.description())


    val hero = characters.Hero(
        name = "Маг",
        gender = "мужской",
        role = "Волшебник",
        level = 3,
        element = "Огонь",
        hp = 100,
        mp = 200
    )

    val smallSpell = Spell(name = "Ог", width = 3, height = 3, symbol = "\uD83D\uDD25")
    val bigSpell = Spell(name = "Очень длинное название заклинания", width = 6, height = 6, symbol = "\uD83D\uDD25")

    println("Может применить маленькое заклинание: ${hero.canCast(smallSpell)}")
    println("Может применить большое заклинание: ${hero.canCast(bigSpell)}")
}