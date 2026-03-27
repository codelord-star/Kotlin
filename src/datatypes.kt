//all datatypes start with a capital letter
fun main(){
    //floating  point numbers (float and double)
        //float
    val tax: Float=10.56F
    print(tax)

        //double
    val x:Double=56.4
    println(x)

    //boolean-true or false
    val is_student:Boolean=true
    println(is_student)
    println(is_student::class)

    //char
    val grade:Char='B'
    println(grade)
    println(grade::class)

    //type conversion toFloat(), toInt(),toDouble()
    val v:Int=30
    println(v)
    val y=v.toDouble()
    println(y)
}