package transport
fun main(){
    val bus=Bus("Krutiak")
    bus.describe()
    bus.move()
    bus.specialAbility()
    val taxi=Taxi("BMW")
    taxi.describe()
    taxi.move()
    taxi.specialAbility()
    val plane=Plane("Boing")
    plane.describe()
    plane.move()
    plane.specialAbility()
}
