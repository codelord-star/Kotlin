fun main(){
    print("What is your name? ")
    var name=readLine()
    print("what are you learning?")
    var course=readLine()
    println("Hello, good afternoon $name")
    println("$course is really interesting")

    //ask for two no.s and print sum
    print("Enter first number")
    var num1=readln().toIntOrNull() ?:0
    print("Enter second number")
    var num2=readln().toIntOrNull() ?:0
    var sum=num1+num2
    println("The sum of $num1 and $num2 is $sum")



}