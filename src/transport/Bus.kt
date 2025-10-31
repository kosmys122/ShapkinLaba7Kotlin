package transport

class Bus(name:String):Transport(name=name,speed=50,capacity=20) {
    override fun move(){
        println("Driving through the city.")
    }

    override fun specialAbility() {
        println("Accommodates many people.")
    }

}