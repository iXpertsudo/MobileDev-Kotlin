class Dog(var breed: String, var age:Int, var gender: String,){

    fun bark(){
        println("Woof!!  Woof!!")
    }

}

fun main() {

    var dog1 = Dog(breed = "Bulldog", age = 7, gender = "Male")
    println(dog1.breed)
    dog1.bark()




    var dog2 = Dog(breed = "Siberian Husky", age = 5, gender = "Female")
}