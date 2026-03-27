class Car(){
    var model: String = ""
    var make: String = ""
    var color: String = ""
    var cost: Double = 0.0

    fun car_intro(){
        println("Model: $model, Make: $make, Color: $color, Cost: $cost")
    }
}
fun main(){
    val car1 = Car()
    car1.model="Mercedece-Benz"
    car1.make="C180"
    car1.color="Black"
    car1.cost = 2680000.00
}