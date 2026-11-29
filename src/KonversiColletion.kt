//Di kotlin kita bisa melakukan konversi collection ke jenis collection yang lain secara mudah
//misalkan kita ingin mengubah dari array ke Lits, atau dari range ke set atau dari set ke list
//semua function dimulai dengan kata "to", misal toList, toSet, toMutabelList

fun main(){
    val listData: List<String> = listOf("Faiz", "Hannan", "Hakim")
    val mutableListDariList: MutableList<String> = listData.toMutableList()
    val setdariMutableList: Set<String> = mutableListDariList.toSet()
}