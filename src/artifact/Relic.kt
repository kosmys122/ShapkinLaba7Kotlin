package artifact

class Relic(name:String): MagicItem(name=name,power=50,rariry="Epic") {
    val origin:String="эльфийское"
    var charges:Int=3
    override fun use(){
        if (charges>0){
            println("Вы использовали реликвию.")
            charges--
            println("Осталось зарядов $charges")
        }
        else{
            println("У вас не осталось больше зарядов")
        }
    }
    override fun describe() {
        println("$name, $power, $rariry, $origin, $charges")
    }
}