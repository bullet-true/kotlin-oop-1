import kotlin.random.Random
import kotlin.random.nextInt

fun main() {
    println("Введите количество итераций (больше 0):")
    val n = readln().toUIntOrNull() ?: return
    NatureReserve().getRandomAction(n.toInt())
}