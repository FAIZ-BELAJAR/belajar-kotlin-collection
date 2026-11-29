//Mutable list adalah lish yang mutable artinya datanya bisa diubah selama program berjalan setelah di buat
//funciton di mutable list adalah
//add untuk menambah data akan mereturn true jika berhasil akan return true
//remove untuk menghapus sebuah data akan mereturn true jika berhasil
//addAll untuk memasukan sebuah colection langsung ke dalam mutable list
//removeAll akan menghapus semua data uang ada di dalam collections input
//retainAll
//clear
//set
//dan sisanya mutable list juga memiliki semua function kelas list sebelumnya
//karna sebetulnya MutableList adalah turunan dari kelas List

typealias Op1 = (data: List<String>, target: MutableList<String>) -> Throwable
class PenambahanException(message: String): Throwable(message){}
fun main(){
    val mutableList: MutableList<String> = mutableListOf("Faiz", "Hannan", "Hakim")
    val tambahinNamaNama: Op1 = fun (data: List<String>, target: MutableList<String>): Throwable {
        var i = 0
        while (i < data.size){
                if (!target.add(data.get(i))){
                    return PenambahanException("Gagal woilah")
                }
            i++
        }
        return Throwable("Berhaisl cik")
    }

    val tambahinNamaCaraSimple = fun(data: List<String>, target:MutableList<String>): Throwable {
        for(d in data){
            if (!target.add(d)){
                return PenambahanException("Gagal cikk")
            }
        }

        return Throwable("Berhasil Pak")
    }


   try {
       tambahinNamaNama(listOf("Andhika", "Madya", "Putra"), mutableList)
       tambahinNamaCaraSimple(listOf("Kocak", "Lau", "Mpruy"), mutableList)
   } catch(error: Throwable){
       when(error){
           is PenambahanException -> println("ini gagal men ${error.message}")
           else -> println("berhasil")
       }
   } finally {
       println("penambahan selesai dilakukan")
   }
    println(mutableList)
}