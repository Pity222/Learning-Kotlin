package OOP

class Circle(var radius:Double) {



    val area: Double=Math.PI * radius*radius


    // initializer block

    init{
        println("Area calculated as: $area")

    }


    var circumference:Double=2* Math.PI *radius


    init{

        println("Circumference calculated as: $circumference")

    }


}