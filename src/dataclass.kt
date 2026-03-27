data class  User(val name:String, val email:String, val desc:String){
    fun user_data(){
        println("Username is $name, email: $email, desc: $desc")
    }
}

fun main(){
    val user1=User("Harry Truman","harrytruman@gmail.com", "Admin")
    user1.user_data()
    println(user1)
    //copy
    val user2=user1.copy(name = "Mike")
    println(user2)
}