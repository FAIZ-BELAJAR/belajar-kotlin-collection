//di Kotlin kita bisa mengambil satu element di colection menggunakna posisi
//jika di list kita bisa hanya menggunakan index
//namun di set tidak ada
//tapi tenang aja dengan kita menggunakan function

//elementAt(index) mengambil elemen pada posisi index
//first() mengambil elemen pertama
//last() mengambil elemen terakhir
//elementAtOrNull(index) mengambil element pada posisi index dan akan null jika tidak ada
//elementAtOrElse(index, defaultValue) mengambil elemen pada posisi index dan akan default val jika tidak ada

fun main(){
    val sett = setOf("Faiz", "Hannan", "Hakim")
    println(sett.first())
    println(sett.last())
    println(sett.elementAtOrNull(2))
    println(sett.elementAtOrElse(5, {"Kosong"}))
}