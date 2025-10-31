package transport

class Taxi(name:String):Transport(name=name,speed=80,capacity=5) {
    override fun move(){
        println("Driving through the city.")
    }
    override fun specialAbility() {
        println("It transports people quickly.")
    }
}