fun students(name: Any) {}

fun main() {

    //Standard Library Functions - Already exist

    var number = Math.sqrt(169.0)
    println(number)

    var num = Math.max(23, 56)
    println(num)

    day()
    students(name = "John", age = 7)  // ✅ Fixed: use = not :
}

//User-Defined Functions
fun day() {
    println("Today is Wednesday")
}

fun students(name: String, age: Int) {
    println("$name is $age years old")
}