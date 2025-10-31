package pets

class Bear(name:String): Pet(name=name,speed=50,maxHealth=550){
    val strength: Int=7
    override fun makeSound() {
        println("$name рычит.")
    }
    override fun describe(){
        println("Питомец: $name, Здоровье: $maxHealth, Скорость: $speed, $strength")
    }
}