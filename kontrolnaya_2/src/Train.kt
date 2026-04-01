import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.coroutineScope

class Train(
    number: String,
    departurePoint: String,
    destinationPoint: String,
    departureDate: String,
    departureTime: String,
    travelTime: String
) : AbstractTrain(number, departurePoint, destinationPoint, departureDate, departureTime, travelTime) {

    override fun showInfoWithDelay() {
        Thread.sleep(2000)
        println("=== Вывод информации с задержкой ===")
        printInfo()
    }


    override suspend fun repeatInfo(n: Int) {
        coroutineScope {
            repeat(n) { index ->
                launch {
                    delay(300L)
                    println("---Запуск сопрограммы ${index + 1}/$n ---")
                            printInfo()
                }
            }
        }
    }
}