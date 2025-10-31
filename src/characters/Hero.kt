package characters

import world.Quest

class Hero (
    name:String,
    var gender:String="Неизвестный",
    var role:String="Неизвестный",
    var level:Int=0,
    element:String="Неизвестный",
    hp:Int=0,
    var mp:Int=0,
    val experience: Int=0
): GameCharacter(name,hp,element){
    constructor() : this("","","",0,"Неизвестный",0,0)
    fun sayHello(){
        println("Я - ${name}, мой путь только начинается!")
    }
    fun showStats(){
        println("Имя: $name | Класс: $role | HP: $hp | MP: $mp | Level: $level | Element: $evement")
    }
    fun meditate(){
        println("$name медитирует...")
        mp+=20
        println("Мана восстановлена! Текущая мана: $mp")
    }
    fun takeDamage(amount: Int){
        println("$name получает $amount урона!")
        hp-=amount
        if (hp<0) hp=0
        println("Осталось здоровья: $hp ${die()}")
    }
    fun castSpeel(){
        if (mp-10>=0){
            mp-=10
            println("герой применяет магию")
        }
        else{
            println("Недостаточно маны")
        }
    }
    fun heal(){
        if (mp-10>=0){
            mp-=10
            println("восстанавливает hp на 10")
        }
        else
            println("Недостаточно маны! У вас только $mp")
    }
    fun greet(name: String){
        println("Привет, $name!")
    }
    fun die(){
        if (hp<=0){
            println("«Герой умер")
        }
    }
    fun attack(enemy: Enemy, damage:Int){
        println("$name атакует врага ${enemy.name}!")
        enemy.takeDamage(amount = damage)
    }
    fun castSpeelOn(enemy: Enemy, spellName:String, damage: Int){
        println("$name использует заклинание '$spellName' против ${enemy.name}!")
        if (evement==enemy.evement){
            println("Стихии совпадают! Урон снижен.")
            val reducedDamage=damage/2
            enemy.takeDamage(reducedDamage)
        }else{
            enemy.takeDamage(damage)
        }
        if (mp<0) mp=0
        println("Oсталось маны: $mp")
    }
    fun duel(opponent: Hero){
        println("Дуэль между $name и ${opponent.name} начинается!")
        println("$name атакует первым!")
        opponent.takeDamage(15)
        println("${opponent.name} отвечает!")
        this.takeDamage(15)
        println("Дуэль завершена.")
        println("Состояние героев:")
        this.showStats()
        opponent.showStats()
    }
    fun isAliva(): Boolean{
        return hp>0
    }
    fun canAcceptQuest(quest: Quest):Boolean{
        val canAccept  = when(quest.difficulty.lowercase()){
            "лёгкий"-> level>=1
            "средний"-> level>=3
            "сложный"-> level>=5
            else ->false
        }
        if (canAccept){
            println("$name пожет принять квест <${quest.title}>!")
        } else{
            println("$name неможет принять квест <${quest.title}>. Требуется более высокий уровень")
        }
        return canAccept
    }
}