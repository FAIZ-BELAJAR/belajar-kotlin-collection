//Secara garis besar, ada 2 jenis collection di Kotlin
//1. Immutable, collection yang hanya mendukung operasi readonly
//2. Mutable, collection yang mendukung operasi write juga add edit dan remove, fyi mutable adalah turunan dari immutable

//Semua data Collection adalah turunan dari interface Collection
//Collection Digunakan sebagai general operation terhadap struktur data collection, seperti membaca dan menulis data di collection
//yang sebelunya kita bahas baik List, mutable list, set dll merupakan turunan dari interface Collections
//fyi map bukanlah turunan dari collection jadi kita harus menggunakan method .entry milik map untuk mengckonversinya agar kompatibel dengan type collections
// function funciton dasar yang dimiliki oleh Collection adalah
//size -> memberi tahu size (total ukuran sebuah collection)
//isEmpty -> mengecek apakah (collection ini benar benar kosong)
//contains -> mengecek apakah suatu collection memliiki suatu nilai collections input
//iterator
//containsAll -> apakah sebuah collection memiliki seluruh isi collections lain

fun <type> displayCollection(collection: Collection<type>){
    for (item in collection) println(item)
}
fun main(){
    displayCollection(listOf("Faiz", "Hannan", "Hakim"))
    displayCollection(setOf("Anjay", "Grinjay", "Mabar"))
    displayCollection(mapOf<String, Int>(
        Pair("Makanan", 20)
    ).entries)
    
}