import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import javax.naming.Name

fun main() {

    val trains=ArrayList<Train1>()
    for(i in 1..3)
    {
        println("введите данные для поезда №$i")
        println("номер")
        val number= readLine()!!.toInt()
        println("пункт отправления")
        val departur= readLine()!!
        println("пункт назначения")
        val destantion= readLine()!!
        println("дата отправления")
        val date= readLine()!!
        println("время отправления")
        val time= readLine()!!
        println("время в пути")
        val timetrip= readLine()!!
        trains.add(Train1(number, departur, destantion,date,time, timetrip))
    }
  println("все поезда")
    for (train in trains) {
        train.printinfo()
    }

    println("с задержкой")
    for(n in trains) {
        n.delayedinfo()
    }

   for(b in trains)
   {
       println("поезд №${b.number}=${b.Name()}")
   }

    println("введите n")
    val n= readLine()!!.toInt()
    runBlocking{
        repeat(n) {
            for (t in trains) {
                 launch{
                    t.corotininfo()
                }
            }
        }
    }
}
