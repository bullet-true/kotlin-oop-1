import kotlin.random.Random

open class Animal(energyArg: Int, weightArg: Int, maxAgeArg: Int, nameArg: String) {
    //Первые три свойства проверяются, чтобы вводились только положительные числа
    //Если ввод неверный, то генерируются автоматически
    protected var energy =
        if (energyArg in MIN_ENERGY..MAX_ENERGY) energyArg else Random.nextInt(MIN_ENERGY, MAX_ENERGY)
    protected var weight =
        if (weightArg in MIN_WEIGHT..MAX_WEIGHT) weightArg else Random.nextInt(MIN_WEIGHT, MAX_WEIGHT)
    val maxAge = if (maxAgeArg in MIN_AGE..MAX_AGE) maxAgeArg else Random.nextInt(MIN_AGE, MAX_AGE)
    val name = nameArg.ifBlank { "Unknown animal" }
    //maxAge, name и isTooOld без модификаторов доступа, так как они используются в main для получения информации

    protected open var currentAge = Random.nextInt(2, 10) //текущий возраст генерируется автоматически при создании
    val currentAgeInfo: Int //эта переменная нужна, чтобы "закрыть" currentAge от изменений (т.к. она используется в main для получения информации)
        get() = currentAge
    open val isTooOld
        get() = currentAge >= maxAge

    fun sleep() {
        if (isTooOld) {
            println("$name. Энергия: $energy. Вес: $weight. Текущий возраст: $currentAge. Максимальный возраст: $maxAge. Старый: $isTooOld")
            println("$name слишком стар(а) и не может спать")
        } else {
            println("$name. Энергия: $energy. Вес: $weight. Текущий возраст: $currentAge. Максимальный возраст: $maxAge. Старый: $isTooOld")
            energy += 5
            currentAge += 1
            println("$name спит. Энергия: $energy. Вес: $weight. Текущий возраст: $currentAge. Максимальный возраст: $maxAge. Старый: $isTooOld")
        }
    }

    fun eat() {
        if (isTooOld) {
            println("$name. Энергия: $energy. Вес: $weight. Текущий возраст: $currentAge. Максимальный возраст: $maxAge. Старый: $isTooOld")
            println("$name слишком стар(а) и не может есть")
        } else {
            println("$name. Энергия: $energy. Вес: $weight. Текущий возраст: $currentAge. Максимальный возраст: $maxAge. Старый: $isTooOld")
            energy += 3
            weight += 1
            currentAge = tryIncrementAge(currentAge)
            println("$name ест. Энергия: $energy. Вес: $weight. Текущий возраст: $currentAge. Максимальный возраст: $maxAge. Старый: $isTooOld")
        }
    }

    protected var isMoved = false // переменная нужна для проверки и вывода дополнительного сообщения в наследниках

    open fun move() {
        isMoved = false
        println("$name. До передвижения. Энергия: $energy. Вес: $weight. Текущий возраст: $currentAge. Максимальный возраст: $maxAge Старый: $isTooOld")
        if (energy >= 5 && weight >= 1 && !isTooOld) {
            energy -= 5
            weight -= 1
            currentAge = tryIncrementAge(currentAge)
            isMoved = true
            println("$name. После передвижения. Энергия: $energy. Вес: $weight. Текущий возраст: $currentAge. Максимальный возраст: $maxAge Старый: $isTooOld")
        } else println("Животное $name не может передвигаться - не хватает энергии, веса или слишком старое")
    }

    private fun tryIncrementAge(age: Int): Int {
        return if (!isTooOld && weight >= 1 && energy > 0 && Random.nextBoolean()) age + 1 else age
    }

    open fun giveBirth(): Animal {
        return Animal(
            energyArg = Random.nextInt(1, 10),
            weightArg = Random.nextInt(1, 5),
            maxAgeArg = maxAge,
            nameArg = name,
        ).apply {
            currentAge = 0 //при рождении возраст равен 0
            println("----------------------------------------------------------")
            println(
                "$name родился(родилась). Вес: $weight. Энергия: $energy.\n" +
                        "Текущий возраст: $currentAge. Максимальный возраст: $maxAge. Старый: $isTooOld"
            )
            println("----------------------------------------------------------")
        }
    }

    companion object {
        private const val MIN_ENERGY = 1
        private const val MAX_ENERGY = 10
        private const val MIN_WEIGHT = 1
        private const val MAX_WEIGHT = 5
        private const val MIN_AGE = 1
        private const val MAX_AGE = 10
    }
}