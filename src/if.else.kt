fun main(){
    /*
    if (condition){
    block of code to be executed if true
    }else{
    block of code to be executed if false
    }
    */
    val age=16
    if(age>=18) {
        println("You can drive")
    }else{
        println("You are not eligible to drive")
    }

    //ask for age then check if they eligible to vote
    print("What is your age?")
    val user_age=readln().toIntOrNull() ?:0
    if(user_age>=18){
        println("You are eligible to vote")
    }else{
        println("You are not eligible to vote")
    }
}