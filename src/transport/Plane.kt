package transport

class Plane(name:String):Transport(name=name,speed=50,capacity=20) {
    override fun move(){
        println("Flying in the sky.")
    }
    override fun specialAbility() {
        println("It moves people over huge distances.")
    }
}