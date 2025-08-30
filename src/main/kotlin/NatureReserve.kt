import kotlin.random.Random
import kotlin.random.nextInt

class NatureReserve {
    private val listOfAnimals = mutableListOf(
        Bird(10, 4, 9, "Eagle"),
        Bird(8, 3, 7, "Owl", 2),
        Bird(7, 2, 5, "Duck", 3),
        Bird(6, 2, 5, "Pigeon"),
        Bird(4, 1, 4, "Parrot", 1),
        Fish(8, 2, 5, "Goldfish", 1),
        Fish(7, 5, 8, "Shark"),
        Fish(5, 1, 4, "Bluefish", 2),
        Dog(9, 8, 10, "Husky", 3),
        Dog(5, 7, 9, "Laika"),
        Animal(9, 8, 10, "Crocodile"),
        Animal(6, 5, 8, "Monkey"),
        Animal(4, 7, 9, "Koala")
    )
    private val offspringList = mutableListOf<Animal>()

    init {
        val sumOfAnimals = listOfAnimals.size
        val birds = listOfAnimals.filterIsInstance<Bird>().count()
        val fishes = listOfAnimals.filterIsInstance<Fish>().count()
        val dogs = listOfAnimals.filterIsInstance<Dog>().count()
        val otherAnimals = sumOfAnimals - birds - fishes - dogs

        println(
            "В исходном заповеднике всего $sumOfAnimals животных. " +
                    "Из них $birds птиц(ы), $fishes рыб(ы), $dogs собак(и) и $otherAnimals других животных."
        )
    }

    fun getRandomAction(n: Int) {
        for (i in 1..n) {
            println(
                """*************************************************************************************************
            |************************************ НАЧАЛО $i-Й ИТЕРАЦИИ ****************************************
            |*************************************************************************************************
        """.trimMargin()
            )

            listOfAnimals.forEach {
                when (Random.nextInt(1..4)) {
                    1 -> it.eat()
                    2 -> it.sleep()
                    3 -> it.move()
                    4 -> {
                        if (!it.isTooOld) {
                            offspringList.add(it.giveBirth()) //добавление потомков в отдельный List

                        } else println(
                            "Животное ${it.name} (возраст: ${it.currentAgeInfo}, максимальный возраст: ${it.maxAge}) " +
                                    "слишком старое и не может давать потомство"
                        )
                    }
                }
            }

            println("\nКоличество родившихся животных на конец $i-й итерации: ${offspringList.size}")

            listOfAnimals.addAll(offspringList) //добавление потомков в общий List
            offspringList.clear()

            println(
                "Количество старых животных на конец $i-й итерации: ${listOfAnimals.count { it.isTooOld }}\n" +
                        "Количество животных в заповеднике на конец $i-й итерации: ${listOfAnimals.size}"
            )

            listOfAnimals.removeIf { it.isTooOld }

            println("Количество животных в заповеднике, после удаления старых, на конец $i-й итерации: ${listOfAnimals.size}\n")
            println(
                """*************************************************************************************************
            |************************************* КОНЕЦ $i-Й ИТЕРАЦИИ ****************************************
            |*************************************************************************************************
        """.trimMargin()
            )

            if (listOfAnimals.isEmpty()) {
                println("Животных в заповеднике не осталось. Выходим из цикла.")
                break
            }
        }
    }
}