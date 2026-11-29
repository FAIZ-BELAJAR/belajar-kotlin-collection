//di kotlin kita bisa mendapatkan collection dengan urutan data terbalik dari data aslinya

//function untion

//reversed() membuat collection baru dengan urutan terbalik dari collection
//asReversed() membuat view terhadap collection dengan urutan terbalik, jika collection aslinya berubah view pun akan ikut berubah

fun main(){
    val list1 = mutableListOf("Faiz", "hannan", "Hakim")
    val listReverse = list1.reversed()
    val listAsReverse = list1.asReversed()
    println(listReverse)
    println(listAsReverse) // as reversed mengacu pada memori asli si referensi
    list1.add("kocak")
    println(listAsReverse) // makanya hasilnya nambah
    println(listReverse) // sementara ini tidak
}