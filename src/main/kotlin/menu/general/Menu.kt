package menu.general

abstract class Menu() {
    protected val menuItems = mutableListOf<MenuItem>()
    private var isRunning = true

    private fun showCommands() {
        println("\n------ Меню ------")
        menuItems.forEachIndexed { index, item ->
            println("  ${index}. ${item.name}")
        }
        println("------------------")
        print("Выберите пункт: ")
    }

    protected abstract fun refreshMenu()

    fun start() {
        isRunning = true
        while (isRunning) {
            menuItems.clear()
            refreshMenu()

            showCommands()

            val input = readlnOrNull()
            val index = input?.toIntOrNull()

            if (index == null || index !in menuItems.indices) {
                println("Ошибка: Введите число от 0 до ${menuItems.size - 1}")
                continue
            }

            menuItems[index].action()
        }
    }

    fun exitMenu() {
        isRunning = false
    }

    fun readNonEmpty(message: String): String {
        while (true) {
            println(message)
            val input = readlnOrNull()?.trim()
            if (!input.isNullOrEmpty()) {
                return input
            }
            println("Ввод не может быть пустым, попробуйте ещё раз")
        }
    }
}