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
//    val escortQuest= Quest(
//        title = "Сопроводи торговца до деревни",
//        duration = 4,
//        reward = 120,
//        difficulty = "Средний",
//        questType = QuestType.ESCORT
//    )

//Задание 1
    val quests= listOf<Quest>(
        Quest("Квест1",1,1200,"Легко",QuestType.EXPLORE),
        Quest("Квест2",5,20,"Сложно",QuestType.DELIVERY),
        Quest("Квест3",2,100,"Нормально",QuestType.ESCORT),
        Quest("Квест4",5,250,"Сложно",QuestType.ELIMINATION),
        Quest("Квест5",8,270,"Нормально",QuestType.EXPLORE),
        Quest("Квест6",9,290,"Нормально",QuestType.ESCORT),
        Quest("Квест7",10,210,"Сложно",QuestType.ESCORT),
        Quest("Квест8",15,140,"Нормально",QuestType.ESCORT),
        Quest("Квест9",7,35,"Легко",QuestType.BOSSFIGTH),
        Quest("Квест10",4,25,"Сложно",QuestType.EXPLORE),
        Quest("Квест11",3,87,"Сложно",QuestType.DELIVERY)
    )
    fun Explore(a:List<Quest>){
        for (i in 0..a.size-1){
            if (a[i].questType.toString()=="EXPLORE"){
                a[i].describe()
                a[i].printInfo()
            }
        }
    }
    Explore(quests)
}