package models

class Note(
    val title: String,
    private var content: String
) {
    fun showContent() {
        println("\n--- Содержание заметки ---")
        println(content)
        println("--------------------------")
        println("Нажмите Enter, чтобы вернуться\n")
        readLine()
    }

    fun updateContent(newContent: String) {
        content = newContent
    }

    fun deleteFrom(archive: Archive) {
        archive.notes.remove(this)
        println("Заметка удалена")
    }
}