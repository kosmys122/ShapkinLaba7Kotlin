package world

import pets.Bear

class SpecialOperation(
    title: String,
    reward: Int,
    val requiredClearance:Int,
    val isCovert: Boolean
) : Mission(title,reward){
    fun showReward(){
        println("Требуется допуск: $requiredClearance")
        println("Режим секретности: ${if (isCovert)"Совершенно секретно" else "Обычный"}")
    }

    override fun describe() {
        println("Спецоперация '$title'. Уровень допуска: $requiredClearance, режим: ${if (isCovert) "Секретно" else "Открыто"}, награда $reward")
    }




}