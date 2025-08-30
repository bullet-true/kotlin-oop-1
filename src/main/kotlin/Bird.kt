import kotlin.random.Random

//Создаем два конструктора, чтобы можно было явно указать конкретный возраст животного
//Если возраст не указывается, то он генерируется автоматически
class Bird(
    energyArg: Int,
    weightArg: Int,
    maxAgeArg: Int,
    nameArg: String,
    currentAgeBird: Int
) : Animal(energyArg, weightArg, maxAgeArg, nameArg) {
    constructor(
        energyArg: Int,
        weightArg: Int,
        maxAgeArg: Int,
        nameArg: String
    ) : this(energyArg, weightArg, maxAgeArg, nameArg, Random.nextInt(2, 10))

    override var currentAge = currentAgeBird

    override fun move() {
        super.move()
        println(if (isMoved) "$name летит" else "$name не может лететь - не хватает энергии, веса или птица слишком стара")
    }

    override fun giveBirth(): Bird {
        return Bird(
            energyArg = Random.nextInt(1, 10),
            weightArg = Random.nextInt(1, 5),
            maxAgeArg = maxAge,
            nameArg = name,
            currentAgeBird = 0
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