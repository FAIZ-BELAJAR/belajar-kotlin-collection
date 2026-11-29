//sama seperti yang lain aplagi sebagai induk, collectons itu tak bisa diubah setelah di insialaisasi
//untuk membuat nya bisa diubah saat prgram berjalan kita gunakan MutableCollection

//function function di MutableCollection
//iterator
//add
//remove
//adAll
//removeAll
//retainAll
//clear

fun <T> displayMutableCollection(collecton: MutableCollection<T>){
    for (e in collecton){
        println(e)
    }
}


fun main(){
    displayMutableCollection(mutableListOf("Faiz", "Hannan", "Hakim"))
    displayMutableCollection(mutableSetOf("Anjay", "Grinjay", "Mabar"))
    displayMutableCollection(mutableMapOf<String, Int>(
        Pair("Makanan", 20)
    ).entries)
}