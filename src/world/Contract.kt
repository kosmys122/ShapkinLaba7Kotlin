package world

class Contract (
    title: String,
    var clientName:String,
    var taskDescription:String,
    reward:Int,
    var isUrgent:Boolean=false
): Mission(title,reward){
    fun printContractInfo(){
        println("Заказчик: $clientName")
        println("Задача: $taskDescription")
        println("Награда: $reward")
        println("Срочность: ${if (isUrgent) "Срочно!" else "Обычный контракт"}")
    }
}