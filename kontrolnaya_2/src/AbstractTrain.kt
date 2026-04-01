abstract class AbstractTrain(
    val number: String,
    val departurePoint: String,
    val destinationPoint: String,
    val departureDate: String,
    val departureTime: String,
    val travelTime: String
) : TrainInterface {


    fun printInfo() {
        println("Поезд №$number")
        println("Отправление: $departurePoint")
        println("Назначение: $destinationPoint")
        println("Дата отправления: $departureDate")
        println("Время отправления: $departureTime")
        println("Время в пути: $travelTime")
        println("------------------------")
    }


    abstract override fun showInfoWithDelay()
    abstract override suspend fun repeatInfo(n: Int)
}