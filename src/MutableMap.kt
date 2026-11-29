//Jika sebelumnya Map itu tak bida diubah lagi setelah inisialisasi
//maka MutableMap bisa diubah isinya (ditambah / dikurang) selama program sedang berjalan

//function function di MutableMap
//put -> UNtuk memasukan data ke dalam mutable map
//remove -> untuk menghapus data di dalam mutable map
//putAll -> untuk memasukan sebuah map ke mutablemap
//clear -> untuk menghapus semua data
//MutableEntry
//  ->setValue -> untuk set value di mutableEntry
//sisanya sama dengan Map karna sebetulnya MutableMap adalah turunan dari class Map

fun main(){
    val mutableMapNilai: MutableMap<String, Int> = mutableMapOf(
        Pair("Faiz", 100),
        Pair("Hannan", 100),
        Pair("Ayam", 10)
    )

    mutableMapNilai["PakEko"] =34
    mutableMapNilai["Rizki"] = 29

    for ((nama, nilai) in mutableMapNilai){
        println("hai $nama nilai kamu $nilai")
    }
}