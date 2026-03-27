//arithmetic operators +,-,*,/,%
fun main(){
    var x:Int=30
    var y:Int=50
    //addition
    println("The sum of $x and $y is ${x+y}")

    //subtraction
    println("The difference of $y and $x is ${y-x}")

    //multiplication
    println("The product of $x and $y is ${x*y}")

    //division /
    println("$y divide by $x is ${y/x}")

    //modulus %
    println("$y modulus $x is ${y%x}")

    //increment ++
    ++x
    println(x)

    //decrement --
    --y
    println(y)

    //LOGICAL OPERATORS and $$,or ||, not !
    var a=5

    //and $$- returns true if both statements are true
    println(a>3 && a<6)
    println(a>3 && a<4)

    //or ||- returns true if one of the statements is true
    println(a>3 || a<6)
    println(a>3 || a<4)
    println(a<3 || a<4)

    //not !- returns true if both are false
    println(!(a>3))
    println(!(a<4))

    //ASSIGNMENT OPEARATORS =,+=,*=,/=
    a+=10 //a=a+10
    println(a)

    //NULL SAFETY OPERATORS
    //?.-safe call
    //?:-elvis operator     returns the right hand value if the left is null
    //!!- not-null assertion  -  converts a value to not-null type
    // not-null type

}

