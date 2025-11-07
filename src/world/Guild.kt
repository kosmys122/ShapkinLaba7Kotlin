package world
fun main(){
//    val quest= Quest("Рлиск артефакта",3,800,"Средний")
//    val contract= Contract("Защита каравана","Гильдия купцов","Охрана груза",1200)
//    val spevialOp= SpecialOperation("Операция 'Тень'",2500,2,true)
//    println("Информация о квесте")
//    println("Название: ${quest.title}, Награда: ${quest.reward}")
//    println("\nИнформация о контракте:")
//    println("Название: ${contract.title}, Заказчик: ${contract.clientName}")
//    println("\nИнформация о спецоперации:")
//    println("Название: ${spevialOp.title}")
//    spevialOp.showReward()
//    val missions = listOf<Mission>(
//        Quest ("Охота на монстров", 3, 600, "Средний"),
//        SpecialOperation("Ночной рейд",1500, 2, true),
//        Contract ("Сопровождение каравана","Гильдия Торговцев", "Доставить груз через лес",800,true)
//    )
//    for (mission in missions) {
//        mission.describe()
//        println("Высокая награда? ${if (mission.isHighReward()) "Да" else "Нет"}")
//        println()
//    }
    val escortQuest= Quest(
        title = "Сопроводи торговца до деревни",
        duration = 4,
        reward = 120,
        difficulty = "Средний",
        questType = QuestType.ESCORT
    )





}