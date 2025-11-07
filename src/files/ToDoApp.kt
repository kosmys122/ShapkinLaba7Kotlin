package files
import java.io.File
fun main(){
//val file=File("demo.txt")
//    println("Создаём или перезаписываем файл...")
//    file.writeText("Привет!\n")
//    println("Текущее содержание файла:")
//    println(file.readText())
//    println("Прочитаем файл построчно (readLines):")
//    val lines=file.readLines()
//    for ((index,line) in lines.withIndex()){
//        println("${index+1}: $line")
//    }
//    println("Добавим новую строку с помощью addendText...")
//    file.appendText("Это новая строка!\n")
//    println("Строка добавлена.")
//    println("Текущее содержимое файла:")
//    println(file.readText())
//    println("Прочитаем файл построчно (readLinas):")
//    for ((index,line) in lines.withIndex()){
//        println("${index+1}: $line")
//    }
//    val file=File("toDo.txt")
//    println("Добро пожаловать в To-Do приложение!")
//    while (true){
//        println("Введите задачу (или 0 для вызода): ")
//        val userInput=readln()
//        if (userInput=="0"){
//            break
//        } else{
//            file.appendText("$userInput\n")
//            println("Задача сохранена!")
//        }
//    }
//    println("\nВаш список задач:")
//    println(file.readText())
    val file=File("toDo.txt")
    while (true){
        println("\n=== МЕНЮ ЗАДАЧ ===")
        println("1 - Добавить задачу")
        println("2 - Показать всё задачи")
        println("3 - Удалить задачу")
        println("0 - Выход")
        println("Выберите действие: ")
        when (readln()){
            "1"->{ /* Добавление задачи */ }
            "2"->{ /* Просмотр задач */ }
            "3"->{ /* Удаление задачи */ }
            "0"->{ /* Выход */ }
            else -> println("Некорректный ввод. Попробуйте снова.")
        }
        when (readln()){
            "1"->{
                println("Введите новую задачу: ")
                val task=readln()
                file.appendText("$task\n")
                println("Задача добавлена.")
            }
            "2"->{
                println("Все задачи:")
                if(file.exists()&&file.readLines().isNotEmpty()){
                    file.readLines().forEachIndexed { index, task -> println("${index+1}. $task")}
                } else{
                    println("Список задач пуст.")
                }
            }
            "3"->{
                val tasks=file.readLines().toMutableList()
                if (tasks.isEmpty()){
                    println("Список задач пуст.")
                } else{
                    println("Задачи для удаления:")
                    tasks.forEachIndexed { index, task -> println("${index+1}. $task") }
                    println("Введите номер задачи для удаления: ")
                    val num=readln().toIntOrNull()
                    if (num==null || num !in 1..tasks.size){
                        println("Некорректный номер.")
                    }else{
                        val removed=tasks.removeAt(num-1)
                        file.writeText("")
                        tasks.forEach { file.appendText("$it\n") }
                        println("Задача \"$removed\" удалена.")
                    }
                }
            }
            "0"->{
                println("Выход из программы")
                break
            }
        }
    }
















}