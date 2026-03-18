fun main() {

    //While Loop

    var num = 20

    while (num <= 25){
        println("Number is $num")
        num++
    }

    //For Loop
    for (x in 30..40){
        println("Number : $x")
    }

    for (letter in 'a' ..'d'){
        println("Letter : $letter")
    }


    //Arrays
    var cars = arrayOf("Volvo", "Toyota", "Volkswagen")
    for (car in cars){
        println("$car")
    }









}