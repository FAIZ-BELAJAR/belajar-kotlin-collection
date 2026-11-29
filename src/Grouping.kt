//Grouping adalah operasi untuk meng grup kan element element yang ada di collection
//ada 2 jenis nanti hasilnya

//1. groupBy((T) -> K): Map<K, List<T>> Menggabungkan collection menjadi group Map<K, List<T>>
//2. groupingBy((T) -> K): Grouping<K, T> menggabungkan collection menjadi object Grouping<K,T>

//Materi Grouping akan dibahas di lain waktu

fun main(){
    val list1 = listOf("A", "a", "a", "a", "b", "b", "b", "b", "c", "c","c")
    val map:Map<String, List<String>> = list1.groupBy { huruf -> huruf }
    println(map)
    if (map.contains("A")){
        map.minus("A")
    }

    println(map)
}
