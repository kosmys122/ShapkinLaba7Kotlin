package world

class Quest (
    title: String,
    var duration: Int,
    reward: Int,
    var difficulty: String,
    val questType: QuestType
): Mission(title,reward){
    fun printInfo() {
        println("Название квеста: ${this.title} Время выполнения: ${this.duration} Награда: ${this.reward} золотых Уровень сложности: ${this.difficulty}, Тип квеста: ${questType.description}")
    }
    //constructor() : this("",0,0,"")
    constructor(name:String): this(name,0,0,"",questType=QuestType.ESCORT)
    fun isHard(): Boolean{
        return difficulty.lowercase()=="сложный"
    }
    fun goldPerHour():Int{
        require(duration>=0 && reward>=0){"Длительность и награда не могут быть отрицательными!"}
        if (duration==0) return 0
        return reward/duration
    }
    override fun describe(){
        println("Квест '$title' на $duration часов, сложность: $difficulty, награда: ${reward} золотых")
        println("Тип квеста: ${questType.description}")
    }
    fun qoldPerHour():Int{
        require(duration>=0){"Длительность не может быть отрицательной!"}
        return  if (duration==0) 0 else reward/duration
    }

}