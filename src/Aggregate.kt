//kotlin memiliki berbagai operasi untuk melakukan aggregate

//max dan min -> untuk mengambil nilai max atau minimum dalam sebuah collection
//average untuk emngambil nilai ratarata dalam sebuah collection
//sum untuk mengambil nilai jumlah seluruh elemen
//count untuk menghitung berapa banyak elemen sama saja dengan size

fun main(){
    val angka: List<Int> = (1..100).toList()
    println(angka.max())
    println(angka.min())
    println(angka.average())
    println(angka.sum())
    println(angka.count())
    println(angka.size)
}