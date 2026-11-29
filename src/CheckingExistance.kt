//kotlin mendukung operasi untuk mengecek apakah dalam collection terdapat data yang kita cari

//funcitn function

//contains(elemet): Boolean mengecek apakah terdapat element di collection
//containsAll(Collection<T>): Boolean mengecek apakah terdapatelement collection T di collection
//isEmpty(): Boolean mengecek apakah collection kosong jika kosong maka trus
//isNotEmpty(): Boolean mengecek apakah collection tidak kosong

fun main(){
    val range = (1..100).toList()
    println(range.contains(60))
    println(range.containsAll(listOf(4,34,34,34,234,23,3)))
}