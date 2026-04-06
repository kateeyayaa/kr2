abstract class trainbase (
    val number: Int,
    val departur: String,
    val destantion: String,
    val date:String,
    val time:String,
    val timetrip: String
):train
{
    fun printinfo()
    {
        println("поезд №"+number+",пункт отправления "+departur+",ункт назначения "
        +destantion+", дата отправления "+date+",время отправления "+time+",время в пути "+timetrip)
    }
}