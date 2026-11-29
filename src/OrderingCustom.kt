//Selain menggunakan comarable bawaan kotlin, kita juga bisa membuat comparable sendiri
//ini cocok untuk mengurutkan data yang kita buat sendiri

//function function

//sortedBy(selector (T)-> R) mengurutkan collection secara ascending menggunakan selector
//sortedBtDescending(selector: (T) -> R) mengurutkan collecton secara descending menggunakan selector
//sortedWith(comparator<T>) mengurutkan collection dengan comparator<T>

data class Fruit(val name: String, val quantity: Int)

fun main(){
    val fruits: List<Fruit> = listOf(Fruit("Jerik", 20), Fruit("Apel", 10))
    println(fruits.sortedBy { buah -> buah.quantity })
    println(fruits.sortedBy { buah -> buah.name })
    println(fruits.sortedWith( Comparator {buah, buahb ->
        buah.name.compareTo(buahb.name)
    } )) // Comparator ini beneran dibikin untuk membuat comparator sendiri
}