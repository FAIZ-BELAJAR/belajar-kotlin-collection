//Sebenarnya adalagi superclass diatas collection interface
//yaitu adalah Iterable
//Iterable adalah general operaton untuk melakukan operasi Iterasi data di collection atau menghapus data di collection
//contoh saat ita melakukan foreach sebenarnya kotlin memanggil si iterable nya


//function di Iterable
//iterator -> mengembalikan sebuah object namanya iterator
//nah di dalam iterator ada juga 2 method yakni
//next -> untuk berpindah ke record selanjutnya
//hasNext -> untuk mengecek aakah ada data selanjutnya?

fun <T> iterableCheckLoop(iterable: Iterable<T>){
    val iterator = iterable.iterator()
    while(iterator.hasNext()){
        println(iterator.toString())
       iterator.next()
    }
}

fun main(){
    iterableCheckLoop(listOf("Faiz", "Hannan", "Hakim"))
}