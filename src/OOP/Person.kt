package OOP

import com.sun.tools.attach.AgentLoadException
import javax.print.DocFlavor

   open class Person (var Firstname: String="robert", var Lastname: String="sonny", var age:Int=20) {


    // en metod som kallar två namn

    val fullName: String
    get() = "$Firstname $Lastname"



    //

    constructor(adding_value:Int):this() {

        age += adding_value

    }

    constructor(extra_meaning:String):this() {


        Firstname+=extra_meaning

    }





      // olika typer av variabler i denna klass


     val score1:Int=200
     val score2:Int=200
    val name_1:String="bobby"





    fun function2(){

        println("this is your function")
    }



}