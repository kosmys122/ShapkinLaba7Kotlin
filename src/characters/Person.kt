package characters
import world.Quest
import world.QuestType
fun main(){
//    val blacksmith=NPC("Кузнец Ульфрик", hasQuest=true)
//    println(blacksmith.qiveQuest())
//    blacksmith.trade()
//    val dragon=Boss ("Алдуин", 500,"Огонь", phaseCount = 4, isFinalBoss = true)
//    dragon.startPhase (phaseNumber = 2)
//    println(dragon.dropLoot())
//    dragon.takeDamage (amount = 150)
//    val enemy:GameCharacter =Enemy("Джин",80,"Магия")
//    val hero:GameCharacter =Hero ("Наруто")
//    val npc:GameCharacter =NPC("Tорговец")
//    (enemy as Enemy).takeDamage(20)
//    enemy.takeDamage(20)
//    println(enemy.name)
    val trader= Trader("Ральф")
    trader.addQuest(Quest("Собрать травы",2,50,"Лёгкий", QuestType.DELIVERY))
    trader.addQuest(Quest("Убить волков",3,100,"Средний", QuestType.ELIMINATION))
    trader.showAvaliableQuests()
    val selectedQuest=trader.giveQuest(1)
    selectedQuest.describe()





}