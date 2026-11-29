//di kotlin terdapat juga operasi yang khusus untuk tipe data set

//function function

//union(collection) mengembalika semua element dari kedua set
//intersect(collection) mengembalikan semua elemen yang terdapat di kedua set
//substract(collection) mengembalikan semua element yang tidak dimiliki oleh set

fun main(){
    val number1 = (1..10).toSet()
    val number2 = (6..15).toSet()

    println(number1.union(number2))
    println(number1.intersect(number2))
    println(number1.subtract(number2))
}