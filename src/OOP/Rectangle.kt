package OOP

class Rectangle {



    val width: Int
    val height: Int

    //constructor
    constructor(width: Int, height: Int) {

        require(width > 0 && width<100) { "Width must be greater than zero!, but was $width" }
        require(height > 0 && height<100) { "Height must be greater than zero!, but was $height" }
        require(width<100)
        this.width = width
        this.height = height

    }




}