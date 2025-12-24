import OOP.Car
import OOP.Human
import OOP.Person
import OOP.Person2
import OOP.Rectangle
import OOP.test3

fun main() {

//
//    val p1= Person()
//    p1.age=3000
//    println("Your fistname is ${p1.Firstname} and your secondname is ${p1.Lastname} +${p1.age}")
//    p1.fullName
//
//
//    val p2= Person(5)
//    println("your age is ${p2.age}")
//
//    val p3= Person("sonny")
//
//    val mybook= test3(33,"sonny","gonny",20,200)



//
//    val human= Human()

//    var rectangle1= Rectangle(2000,-300)
    var person2= Person2("Hello",20)
    var person2_2= Person2(20)











//
//
//    println("Score is ${100+2000}")
//
//
//
//    //////////////////////////////////////////////////////////////////
//    ///////////////////77 Array
//    val arr=arrayOf(1,2,3,4,5)
//
//    val arr2=arr.clone()
//
//    println(arr2.contentToString())
//
//    println(arr[1])
//    println(arr[2])
//
//
//    // deklarerar arrays int
//
//
//    val array_int: IntArray=intArrayOf(1,2,3,4,5,400,5000,500,6000,6000,40)
//    println("Please tell us your age? ")
//    val age=Integer.valueOf(readLine())
//
//
//
//    val testcar= Car()
//    testcar.info()
//
//
//
//








}



private fun array_lista() {
    val list = listOf<String>("A", "B", "C", "D", "E", "F", "G", "H", "I", "J")
    val map = mapOf(1 to "how", 2 to "sonny", 3 to "robert", 4 to "sonny", 5 to "bob")
}

private fun metod() {
    println("Enter your age? ")
    val age = Integer.valueOf(readLine())
    val isthis = if (age >= 20) println("bad age bro") else println("bro stop")
    println(isthis)
}