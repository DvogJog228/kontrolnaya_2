import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll

fun main() = runBlocking {
    println("=== Вариант 6: Класс «Поезд» ===")
    println()


    val trains = arrayOfNulls<Train>(3)


    for (i in trains.indices) {
        println("Введите данные для поезда ${i + 1}:")

        print("Номер поезда: ")
        val number = readlnOrNull() ?: "Неизвестно"

        print("Пункт отправления: ")
        val departurePoint = readlnOrNull() ?: "Неизвестно"

        print("Пункт назначения: ")
        val destinationPoint = readlnOrNull() ?: "Неизвестно"

        print("Дата отправления (ДД.ММ.ГГГГ): ")
        val departureDate = readlnOrNull() ?: "Неизвестно"

        print("Время отправления (ЧЧ:ММ): ")
        val departureTime = readlnOrNull() ?: "Неизвестно"

        print("Время в пути (ЧЧ:ММ): ")
        val travelTime = readlnOrNull() ?: "Неизвестно"

        trains[i] = Train(
            number, departurePoint, destinationPoint,
            departureDate, departureTime, travelTime
        )
        println()
    }


    println("Введите количество запусков (n) для repeatInfo:")
    val n = readlnOrNull()?.toIntOrNull() ?: 3
    println()


    println("---Вызов showInfoWithDelay() (с задержкой) ---")
        for (train in trains) {
            train?.showInfoWithDelay()
        }


                println("\n---Вызов repeatInfo(n) в сопрограммах ---")
        val jobs = trains.map { train ->
        async {
            train?.repeatInfo(n)
        }
    }

    jobs.awaitAll()

    println("\n=== Все задачи выполнены ===")
}