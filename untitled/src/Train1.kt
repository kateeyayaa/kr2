import kotlinx.coroutines.delay

class Train1 (
    number:Int,
    departur:String,
    destantion: String,
    date:String,
    time:String,
    timetrip: String
):trainbase(number, departur, destantion, date, time, timetrip){
 override fun delayedinfo()
 { println("ожидание информации о поезде №"+number)
     Thread.sleep(2000)
     printinfo()
 }
    override suspend fun corotininfo()
    {
        delay(1000)
        printinfo()

    }


    fun Name():Int{
        return departur.length+destantion.length
    }

}
