//List adalah collection yang datanya seperti array dan memiliki akses data menggunakan index
//data di list boleh duplicate, artinya kita boleh memasukan data yang sama berkali kali ke dalam sebuah list yang sama
//perbedaan list dan array adalah array itu statid jika sejak awal sudah ditetapkan lengthnya 10 maka hanya 10
//sementara list itu bebas mau dimasukan sebanyak banyak nya


//function di list size untuk melihat size list nya
//isEmpty untuk mengecek apakah sebuah list itu kosong
//contains untuk menngecek apakah sebuah list mengandung element yang dimaksu
//lalu iterator
//contansiAll apakah di dalam list tedapat data collections
//getuntuk mengambil sebuah data
//indexOf untuk mengecek d`ata param ada di dinex ke berapa
//lastIndexOf untuk mengecek sebuah data ada di class index ke berapa
// listIterator
//listItearot
//subList

//fyi List Itu immutable jadi setelah dibuat maka tak akan bisa diubah datanya

fun main(){
    val list: List<String> = listOf("Faiz", "Hannan", "Hakim")

    println(list.get(0))
    println(list.get(1))
    println(list.get(2))
    println(list.indexOf("Faizh"))// jika datanya tidak ada maka akan keluar -1
    println(list.contains("Tidak ada")) // jika tidak ada akan keluar false
}