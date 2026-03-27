class Person(){
    var name: String = ""
    var height: Double = 0.0
    var weight: Double = 0.0
    var gender: String = ""
    var age: Int = 0

    fun intro(){
        println("Hello, my name is $name and I am $age years old. I am $gender. My height is $height m and I weigh $weight kg.")
    }
}
fun main(){
    //create an object
    val person1 = Person()  //constructor
    person1.name = "Walter"
    person1.height = 170.0
    person1.weight = 56.0
    person1.gender = "Male"
    person1.age = 18

    val person2 = Person()
    person2.name = "Lydia"
    person2.height = 165.0
    person2.weight = 54.0
    person2.gender = "Female"
    person2.age = 18
}






