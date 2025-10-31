package artifact

open class MagicItem(
    val name:String,
    val power:Int,
    val rariry:String
) {
    open fun describe(){
        println("$name, $power, $rariry")
    }
    open fun use(){}
}