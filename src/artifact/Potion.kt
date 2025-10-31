package artifact

class Potion(name:String): MagicItem(name=name,power=75,rariry="Common") {
    val effectDuration:Int=15
    val isConsumable:Boolean=true
    override fun use(){
        if (isConsumable){
            println("Испольнованно зелье, подождите чтобы использовать его ещё.")
        }
        else{
            println("Ипсользованное зелье разбилось!")
        }
    }
    override fun describe() {
        println("$name, $power, $rariry, $effectDuration, $isConsumable")
    }
}