package artifact

class Weapon(name:String): MagicItem(name=name,power=50,rariry="Rare") {
    val damageType:String="огонь"
    val isTwoHanded:Boolean=false
    override fun use(){
        println("Наносит $damageType урон силой $power")
    }
    override fun describe() {
        println("$name, $power, $rariry, $damageType, $isTwoHanded")
    }
}