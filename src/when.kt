fun main(){
    print("Enter number to display day of the week")
    var num=readln().toIntOrNull() ?:0
    when(num){
        1 -> println("Today's Sunday")
        2 -> println("Today's Monday")
        3 -> println("Today's Tuesday")
        4 -> println("Today's Wednesday")
        5 -> println("Today's Thursday")
        6 -> println("Today's Friday")
        7 -> println("Today's Saturday")
        else -> println("Invalid input. Enter a number from 1 to 7")
    }
    //program that asks for marks and print grade
    print("Enter your marks: ")
    var marks = readln().toIntOrNull()?:0
    when{
        marks in 80..100 -> println("Grade A")
        marks in 60..79 -> println("Grade B")
        marks in 40..59 -> println("Grade C")
        marks in 20..39 -> println("Grade D")
        marks in 1..19 -> println("Grade E")
        else -> println("Invalid input. Marks range from 1-100")
    }
}