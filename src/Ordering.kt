//Ordering == Natural

//Mengurutkan data sudah menjadi salah satu kebiasaan yang kita lakukan saat membuat program
//kotlin mendukung operasi untuk mengurutkan data collection
//pada materi kotlin generic kita sudah belajar tentang interface Comparable, yaitu interface yang digunakan utuk melakkan perbandingan dua buah object, yang biasanya digunakan untuk mengurutkan data
//secara default tipe data yang ada di kottlin sudah memiliki comparable, oleh karena itu kita tidak perlu membuat comparable sendiri untuk mengurutkan data tersebut

//function function
//sorted() mengurutkan collection secara ascending
//sortedDescending() mengurutkan collection secara descending

fun main(){
    val listangka: List<Int> = listOf(4,2,4234,2,423,423,423,423,54,534,5,4,235,2)
    println(listangka.sorted())
    println(listangka.sortedDescending())
}