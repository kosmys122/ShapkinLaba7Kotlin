package artifact
fun main(){
    val artifacts= listOf(
        Weapon("Посох"),
        Potion("Зелье вреда"),
        Relic("Золотая монета")
    )
    for (a in artifacts){
        a.describe()
        a.use()
        println()
    }
}