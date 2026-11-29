//Filering adalah salah satu operasi collection yang sangat populer
//di kotlin, filtering bisa menggunakan predicate berupa lambda yang berisi kondisi filternya
//jika return predicate tersebut true, maka akan diterima, jika false, maka akan dibuang

//filter((T) -> Boolean) melakukan filtering terhadap collection
//filterIndexed((index, T) -> Boolean) Melakukan filtering terhadap collection, dengan tambahan informasi index
//filterNot((T) -> Boolean) Kebalikan dari filter((T) -> Boolean)
//filterIsInstance<T>() Mengambil hanya data dari instace dari T
//filterNotNull() mengambil hanya data yang tidak null

fun List<String>.LambdEx(lam: (String) -> Boolean): Boolean{
    this.forEach {
        nama -> if (!lam(nama)){
            return false
        }
    }
    return true

}


//Partitioning
//pada filter by predicate, kita akan menghilangkan data yang tidak masuk kondisi filter dengan filtering partition,
// kita akan membagi colllection menjadi dua dimana collection pertama yang masuk filtering dan collection kedua yang tidak masuk filtering
//partition((T) -> Boolean: Pair<List<T>, List<T>) mempartisi collection dengan filtering sehingga menghasilkan pair collection Tyang masuk filter dan collection t yang tidak masuk filter
fun main(){
    val list1 = listOf("Faiz", "Hannan Hakim", "Budi", "ANjay", "pari", "Kucil", "Joko")
    val filternamalebihdari4: List<String> = list1.filter{nama -> nama.length <= 4}
    val olahLamb = fun(i: String): Boolean {
        if (i.isNotBlank() && i == "Faiz"){
            return true
        }

        return false
    }
    println(list1.LambdEx{it -> olahLamb(it)})
    println(filternamalebihdari4)

    val Nilai: List<Int> = listOf(34,78,97,79,49,33,45,6,77,90,100,34,32,22,75,65)
    val (lulus, tak_taklulus) = Nilai.partition { nilai -> nilai >= 75 }
    println("nilai nilai yang lulus $lulus")
    println("nilai nilai yang tidak lulus $tak_taklulus")
}
