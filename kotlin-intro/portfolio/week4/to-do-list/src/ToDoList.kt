// COMP2850 Portfolio: Week 4
// ToDoList class

import kotlinx.datetime.LocalDate
import kotlin.io.path.Path
import kotlin.io.path.forEachLine
import kotlin.io.path.writer

class ToDoList() {
    private val items = mutableListOf<ToDoItem>()

    val size get() = items.size
    val notStarted get() = getItems(ItemStatus.NotStarted).size
    val inProgress get() = getItems(ItemStatus.InProgress).size
    val done get() = getItems(ItemStatus.Done).size
    val overdue get() = getItems(null).filter{it.isOverdue() == true}.size

    constructor(filename: String): this() {
        load(filename)
    }

    fun load(filename: String) {
        // Implement code to read To Do list from a file here
        // See data/to-do.csv for an example of the format
        val path = Path(filename)
        val contents = path.forEachLine{
            val c = it.split(": ")
            add(ToDoItem(LocalDate.parse(c[0]), ItemStatus.valueOf(c[1]), c[2]))
        }
    }

    fun save(filename: String) {
        Path(filename).writer().use {
            for (item in items) {
                it.write("$item\n")
            }
        }
    }

    fun add(vararg item: ToDoItem) = item.forEach { items.add(it) }

    fun deleteDone(): Boolean {
        // Write code here to remove items with status of Done
        // Return true if any were removed, false if none were removed
        if (getItems(ItemStatus.Done).size > 0 ) {
                items.removeAll{it.status == ItemStatus.Done}
            return true
        }else{
            return false
            }
    }

    fun getItems(status: ItemStatus? = null): List<ToDoItem> {
        // Write code here to return a list of items with the matching
        // status, or a list of all items if status argument is null
        if (status == null){
            return items
        }else{
            return items.filter{it.status == status}
        } 
    }

    fun getItemsDueOn(date: LocalDate): List<ToDoItem> {
        // Write code here to return a list of items
        // that are due on the specified date
            return items.filter{it.dueDate == date}
    }
}
