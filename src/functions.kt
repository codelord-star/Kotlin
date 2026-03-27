fun main(){
    println("Hello from main function")
    //calling function
    greet()
    greet()
    display_details("Jacob",18)
    var result=addtwonumbers(14,24)
    println(result)
    println(addtwonumbers(34,24))
    println(multiply(23,65))
}
//our function
fun greet(){
    println("Hello World")
}
//function with multiple parameters
fun display_details(first_name: String, age: Int){
    println("Name is $first_name and I am $age years old")
}
//function with return key word
fun addtwonumbers(x: Int, y: Int):Int{
    return x+y
}
fun multiply(a: Int,b: Int)=a*b //(shorter version)
/*
fun multiply(a:Int, b:Int):Int{
    return a*b
}
*/




