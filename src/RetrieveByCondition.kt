//selain mengambil satu elemen berdasarkan posisi kita juga bisa mengambil single elemen berdasarkan kondisi
//first((T) -> Booolean) mengambil elemen pertama yang sesuai dengan kondisi
//last((T) -> Boolean) mengambil element terakhir yang sesuai dengan kondisi
//firstOrNull((T) -> Boolean) / find mengambil element pertama yang sesuai dengan kondisi, atau null jika tidak ada
//lastOrNull((T) -> Boolean) / findLast mengambil elemen terakhir yang sesuai dengankondisi, atau null jika tidak ada

fun main(){
    val range = (1..20).toSet()
   try {
       println(range.first {angka -> angka > 3})
       println(range.last {angka -> angka > 1000})
       println(range.firstOrNull {angka -> angka >=100})
   } catch(e: Throwable){
       if (e.message == "Collection contains no element matching the predicate."){
           println("angka index tak ditemukan")
       }
   }

}