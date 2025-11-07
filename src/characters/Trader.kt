package characters
import world.Quest
class Trader(
    val name: String,
    private val quests: MutableList<Quest> = mutableListOf()
) {
    //    fun showAvaliableQuests(){
//        println("Доступные квесты от $name:")
//        quests.forEachIndexed { index, quest ->
//            println("${index+1}. ${quest.title} (${quest.questType.description}) - Награда: ${quest.reward} золота")
//        }
//    }
//    fun giveQuest(index:Int): Quest{
//        return quests[index-1]
//    }
//    fun addQuest(quest: Quest){
//        quests.add(quest)
//        println("Квест '${quest.title}' добавлен в список $name.")
//    }
    fun addQuest(quest: Quest){
        quests.add(quest)
        println("Квест ${quest.title} добавлен.")
    }
    fun showAvailableQuests(){
        for (i in 0..quests.size-1){
            println(i+1)
            quests[i].describe()
        }
    }
    fun giveQuest(index: Int): Quest?{
        return quests[index-1]
    }
    fun removeQuest(index: Int){
        if (index<=quests.size){
            quests.removeAt(index-1)
        }else{
            println("Нет такого индекса")
        }
    }
    fun start() {
        while (true) {
            println("\n=== МЕНЮ КВЕСТОВ ===")
            println("1 - Добавить квест")
            println("2 - Показать всё квесты")
            println("3 - Удалить квест")
            println("0 - Выход")
            println("Выберите действие: ")
            when (readln()){
                "1"->{
                    println("Введите название")
                    addQuest(Quest(readln()))
                }
                "2"-> showAvailableQuests()
                "3"-> {
                    println("Введите индекс")
                    removeQuest(readln().toInt())
                }
                "0"->break
            }
        }
    }
}