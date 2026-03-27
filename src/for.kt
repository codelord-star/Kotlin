/*
for (item of collection){
code to execute
}
 */
fun main(){
    //loop through a list
    var students=listOf("Jacob","Jane","Joseph","Anne","Kelvin")
    println(students)
    for (x in students){
        println(x)
    }
    //loop through an
    var fruits=arrayOf("Apple","Pear","Orange","Banana","Watermelon")
    for (fruit in fruits){
        println(fruit)
    }
    //looping through a range
    for (f in 20..26){
        println(f)
    }
    for (r in 'a'..'m'){
        println(r)
    }
}


