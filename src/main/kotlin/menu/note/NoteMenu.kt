package menu.note

import menu.general.Menu
import menu.general.MenuItem
import models.Archive
import models.Note

class NoteMenu(val archive: Archive) : Menu() {
    override fun refreshMenu() {
        menuItems.add(MenuItem("Создать заметку") { createNote() })
        archive.notes.forEach { note ->
            menuItems.add(MenuItem(note.title) {
                NoteView(
                    note,
                    archive
                ).start()
            })
        }
        menuItems.add(MenuItem("Назад") { exitMenu() })
    }

    private fun createNote() {
        val title = readNonEmpty("Введите название заметки:")
        val content = readNonEmpty("Введите текст заметки:")
        archive.notes.add(Note(title, content))
        println("Заметка $title создана")
    }
}