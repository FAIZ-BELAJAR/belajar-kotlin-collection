//di kotlin ada banyak operasi yang khusus dibuat untuk List
//dan oprasi ini bukan turunan dari Iterabledan murni fungsi ekstensi dari List jadi memang "khusus buat list saja"

//function function

//getOrElse(index, (index) -> T) untuk mengambil elemen di index jika tidak ada mengembalikan nilai lambda
//getOrNull(index) mengambil element di index, jika tidak ada, mengembalikan null
//subList(from, to) mengambil semua element dari from (inclusive) ke to (exclusive)
//binarySeach(value) melakukan pencarian menggunakan algoritma binary search
//indexOf(value) mengambil index element yang sama dengan value
//lastIndexOd(value) mengambil index element terakhir yang sama dengan value
//indexOfFirst((T) -> Boolean) mengambil index element yang sama dengan kondisi
//indexOfLast((T) -> Boolean) mengambil index element terakhir yang sama dengan kondisi

fun main(){
    val list: List<String> = listOf("Faiz", "Hannan", "Hakim")

    println(list.getOrNull(10))
    println(list.getOrElse(10){index -> "tidak ada"})
    println(list.subList(0, 2))


    val sortedList = list.sorted()
    println(sortedList)
    println(sortedList.binarySearch("Faiz"))
    println(sortedList.binarySearch("Faiz"))

}