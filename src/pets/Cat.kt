package pets

class Cat(name:String): Pet(name=name,speed=80,maxHealth=150){
    val stealthLevel: Int=3
    override fun makeSound(){
        println("$name мяукает.")
    }
    override fun describe(){
        println("Питомец: $name, Здоровье: $maxHealth, Скорость: $speed, $stealthLevel")
    }
}