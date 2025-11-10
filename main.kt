fun numericOperators(){
    println(1+1)
    println(53-3)
    println(5*300)
    println(5*300.0)
    println(300.0/7)
    println(300/7)
    println(2.times(3))
    println(5.9.plus(3))
    println(30.div(7.0))
}

fun helloWorld(){
    println("Hello World")
}

fun usingTypes(){
    val a: Int = 1000

    val b = a.toDouble()
    println(b)

    val c = a.toString()
    println(c)

    val d = a.toLong()
    println(d)

    val e: Long = 1_000_000_000_000

    println(e)

    val f: Long = 1_000_000_000_000L

    println(f)
}

fun  variableTypes(){
    val a: Int = 5
    var b: Int = 10

    b -= a

    println(b)
}

fun stringsCharacters(){

    fun menu(): String{
        val egg_cnt : Int = 5
        val toast_cnt : Int = 10
        return "I eat $egg_cnt eggs" + "Also I had $toast_cnt toast"
    }

    println ("My meal looked like this: ${ menu() }")
}

fun compareConditionsBooleans(){
    val egg_cnt : Int = 5
    val toast_cnt : Int = 10

    if (egg_cnt in 1..3){
        println("You have not eaten a lot of egss")
    }
    else if(egg_cnt in 4..10){
        println("That is a lot of eggs")
    }
    else {
        println("You are lying")
    }

    val toast_answer: String = when (toast_cnt){
        0 -> "You did not get any toasts?"
        in 1..10 -> "Oh, so you did actually get toasts"
        else -> "You did not leave anything behind?"
    }

    println(toast_answer)
}

fun nullability(){
    val goal_cnt: Int? = null

    if(goal_cnt == null) {
        println("The game did not start yet")
    }
    else{
        println("The number of goals is: $goal_cnt")
    }

}

fun arrays_lists(){
    val menu1 = arrayOf("Fish", "Toasts", "Khinkali", "Some other stuff")

    println(java.util.Arrays.toString(menu1))

    val menu2 = listOf("Burger", "Pizza")

    println(menu2)

    val menus1 = arrayOf(menu1, menu2)

    println(java.util.Arrays.toString(menus1))
    println(menus1.contentDeepToString())

    val menus2 = listOf(menu1, menu2)

    println(menus2)
}

fun loops(){
    val menu1 = arrayOf("Fish", "Toasts", "Khinkali", "Some other stuff")

    print("Menu for today looks like this: ")
    for(food in menu1){
        print("$food ")
    }

    println()


    val menu2 = listOf("Burger", "Pizza", "Khachapuri", "Fish", "Apple", "Banana")
    var i = 0

    while(i < 10){
        if(i >= menu2.size){
            println("Sorry we don't have this much food")
            break
        }
        else{
            println("${i+1} . This is only food here ${menu2[i]}")
        }
        i++
    }
}

fun valFunctions(){
    val apple_cnt: Int = 10

    val apples = if(apple_cnt<10) println("Not some many apples") else println("A lot of apples")

    apples

    val hadFood = true

    val hunger = "I can't really remember if I had food, wait a minute ${if(hadFood) "Oh yes I had" else "Nah I had not, let's eat"}"

    print(hunger)
}

fun defaultValues(){
    fun food(taste: String = "good"){
        println("The food today tasted: $taste")
    }

    food()
    food("bad")
    food(taste = "awful")


    val pizza_temperature: Int = 30
    val have_money: Int = 40

    fun temp(temperature: Int) = temperature >= 30
    fun condition(environment: String) = environment == "Good"
    fun price(cost: Int = 50, budget: Int = 0) = budget >= cost
    fun isFoodGood(temperature: Int, environment: String = "Good", money: Int) = temp(temperature) && condition(environment) && price(budget = money)


    val answer = when( isFoodGood(temperature = pizza_temperature, money = have_money) ){
        true -> "I eat the food and it was good"
        false -> "I did not eat the food"
        else -> "Error"
    }

    println(answer)
}

fun filters(){

    fun foodStartingWithP(food: List<String>) = food.filter { it[0] == 'p' }

    val food = listOf("apple", "pizza", "pasta", "banana", "burger", "popcorn", "khinkali")

    println(foodStartingWithP(food))
    println()


    val foodMap = food.asSequence().map {
        println("eat: $it")
        it
    }

    println("First: ${foodMap.first()}")
    println("All food: ${foodMap.toList()}")
    println()


    val filteredfoodMap = food.asSequence()
        .filter { it[0] == 'p' }
        .map {
            println("eat: $it")
            it
        }

    println("All food: ${filteredfoodMap.toList()}")
}

fun lambdas(){
    val temperature = listOf(20, 30, 40, 50, 100, 1000)

    val half_temperatures: (List<Int>) -> List<Int> = {list -> list.map{ it/ 2} }

    println(half_temperatures(temperature))

    val food = listOf("apple", "pizza", "pasta", "banana", "burger", "popcorn", "khinkali")

    val startWithP: (List<String>) -> List<String> = {list -> list.filter { it.startsWith('p') } }

    println(startWithP(food))
}

fun Homework1(){
    helloWorld()
    numericOperators()
    usingTypes()
    variableTypes()
    stringsCharacters()
    compareConditionsBooleans()
    nullability()
    arrays_lists()
    loops()
}


fun Homework2(){
    valFunctions()
    defaultValues()
    filters()
    lambdas()
}


fun main() {
    Homework1()
    Homework2()
}