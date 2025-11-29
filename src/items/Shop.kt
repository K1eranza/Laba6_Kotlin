package items

fun main() {
    val sword = Item(name = "Меч", type = "оружие", value = 45000)
    val potion = Item(name = "Зелье маны", type = "зелье", value = 350)

    sword.displayInfo()
    potion.displayInfo()


    val unknownItem = Item(name = "Таинственный предмет", type = "артефакт")
    unknownItem.printInfo()
}