package menu.archive

import app.AppData.archives
import menu.general.Menu
import menu.general.MenuItem
import menu.note.NoteMenu
import models.Archive

class ArchiveMenu : Menu() {
    override fun refreshMenu() {
        menuItems.add(MenuItem("Создать архив") { createArchive() })
        archives.forEach { archive ->
            menuItems.add(MenuItem(archive.name) { NoteMenu(archive).start() })
        }
        menuItems.add(MenuItem("Выход из программы") { println("Выход из программы"); exitMenu() })
    }

    private fun createArchive() {
        val name = readNonEmpty("Введите название архива:")
        archives.add(Archive(name))
        println("Архив создан")
    }
}