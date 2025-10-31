package pets
class Eagle(name:String): Pet(name=name,speed=250,maxHealth=50){
    val flightHeight:Int=100
    override fun makeSound() {
        println("$name кричит.")
    }
    override fun describe(){
        println("Питомец: $name, Здоровье: $maxHealth, Скорость: $speed, $flightHeight")
    }
}