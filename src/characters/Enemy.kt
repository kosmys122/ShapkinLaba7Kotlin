package characters

open class Enemy(
    name: String,
    hp: Int,
    element:String
): GameCharacter(name,hp,element){
    constructor() : this("",0,"")
    fun takeDamage(amount: Int){
        println("$name получил урон")
        hp-=amount
        if (hp<0){
            hp=0
        }
        println("оставшееся здоровье $hp")
    }
    fun isStrong():Boolean{
        return hp>100
    }
    fun getThreatLevel():String{
        if (hp<0){
            return "Некорректное здоровье"
        }
        return when{
            hp<=50->"Низкий"
            hp<=150->"Средний"
            else ->"Высокий"
        }
    }
}