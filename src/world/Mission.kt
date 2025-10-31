package world

open class Mission (
    val title: String,
    val reward: Int
){
    fun isHighReward():Boolean{
        return reward>1000
    }
    open fun describe(){
        println("Миссия: $title, Награда: $reward монет")
    }



}