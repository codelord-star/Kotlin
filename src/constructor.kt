class Student(val name: String, val age: Int, val course: String){
    fun info(){
        println("Student's name is $name, age: $age, course: $course")
    }
}

fun main(){
    //create object
    val student1=Student("John",18,"MIT")
    student1.info()

    //another object
    val student2=Student("Mike",18,"Data Science")
    student2.info()
}


