package menu.note

import menu.general.Menu
import menu.general.MenuItem
import models.Archive
import models.Note

class NoteView(val note: Note, val currentArchive: Archive) : Menu() {
    override fun refreshMenu() {
        menuItems.add(MenuItem("Посмотреть") { note.showContent() })
        menuItems.add(MenuItem("Редактировать") { editNote() })
        menuItems.add(MenuItem("Удалить") {
            note.deleteFrom(currentArchive)
            exitMenu()
        })
        menuItems.add(MenuItem("Назад") { exitMenu() })
    }

    private fun editNote() {
        val newText = readNonEmpty("\nВведите новый текст заметки:")
        note.updateContent(newText)
        println("Заметка обновлена\n")
    }
}