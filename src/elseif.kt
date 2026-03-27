/*
else if - used to test for multiple conditions
if (condition1){
block of code to be executed if true
}elseif(condition2){
block of code to be executed if true
}else{
block of code to be executed if both are false
}
 */

//ask user for marks and grade it
fun main(){
    print("Enter your marks: ")
    var mark = readln().toIntOrNull()?:0
    if(mark in 80..100){
        println("You grade is A")
    }else if(mark in 60..79){
        println("You grade is B")
    }else if(mark in 40..59){
        println("You grade is C")
    }else if(mark in 20..39) {
        println("You grade is D")
    }else if(mark in 0..19){
        println("You grade is E")
    }else{
        println("Invalid marks")
    }
}