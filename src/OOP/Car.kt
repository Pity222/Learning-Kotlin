package OOP

class Car(var model:String="",  val make:String="", val year:Int=0,var speed:Int=200 ) {





    fun info(){

        println("I am info")
    }

    fun accelarete(){

        println("I am accelarete")
        speed++

    }

    fun brake(){

        println("I am brake")
        speed--
    }






}