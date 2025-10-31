package transport

open class Transport (
    val name:String="",
    val speed:Int=0,
    val capacity:Int=0
){
    fun describe(){
        println("Car: $name, speed: $speed, capacity: $capacity")
    }
    open fun move(){}
    open fun specialAbility(){}

}