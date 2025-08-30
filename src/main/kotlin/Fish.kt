import kotlin.random.Random

//Создаем два конструктора, чтобы можно было явно указать конкретный возраст животного
//Если возраст не указывается, то он генерируется автоматически
class Fish(
    energyArg: Int,
    weightArg: Int,
    maxAgeArg: Int,
    nameArg: String,
    currentAgeFish: Int
) : Animal(energyArg, weightArg, maxAgeArg, nameArg) {
    constructor(
        energyArg: Int,
        weightArg: Int,
        maxAgeArg: Int,
        nameArg: String
    ) : this(energyArg, weightArg, maxAgeArg, nameArg, Random.nextInt(2, 10))

    override var currentAge = currentAgeFish

    override fun move() {
        super.move()
        println(if (isMoved) "$name плывет" else "$name не может плыть - не хватает энергии, веса или рыба слишком стара")
    }

    override fun giveBirth(): Fish {
        return Fish(
            energyArg = Random.nextInt(1, 10),
            weightArg = Random.nextInt(1, 5),
            maxAgeArg = maxAge,
            nameArg = name,
            currentAgeFish = 0
        ).apply {
            println("----------------------------------------------------------")
            println(
                "$name родился(родилась). Вес: $weight. Энергия: $energy.\n" +
                        "Текущий возраст: $currentAge. Максимальный возраст: $maxAge. Старый: $isTooOld"
            )
            println("----------------------------------------------------------")
        }
    }
}