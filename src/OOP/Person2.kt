package OOP


// 1. Primary Constructor
// 2. init blocks
// 3 secondary blocks

class Person2(val name:String,val age:Int) {



    // this init calls after the primary function


    init{
        require(name.isNotBlank()){"Name must not be blank" }
        require(age > 0){"Age must be greater than zero"}
        println("Name is $name and age is $age")
    }

    init{

        println("Initiallizing Person2 with name $name and age $age")

    }


    fun info(){

        println("$name is $age")
    }



    // skriva ut en secondary constructor

    constructor(age:Int):this("name",age){


        println("Secondary constructor")


    }




}