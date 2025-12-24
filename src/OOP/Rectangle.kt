package OOP

class Rectangle {



    val width: Int
    val height: Int

    //constructor
    constructor(width: Int, height: Int) {

        require(width > 0 && width<100) { "Width must be greater than zero!, but was $width" }
        require(height > 0 && height<100) { "Height must be greater than zero!, but was $height" }
        require(width<100){"Width must be lower than 1000"}

        this.width = width
        this.height = height

    }

    constructor(side:Int){

        require(side>0) { "Width must positive!, but was $side" }
        require(side<100, ){"Width mus be lower than 100 "}



        this.width = side
        this.height = side
    }



}