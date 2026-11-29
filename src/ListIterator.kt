//Sebelumnya kita sudah bahas tentang iterator di iterable dan mutableiterator di mutableiterable
//iterator juga memiliki child interface yaitu ListIterator dan MutableListIterator
//Function di ListIterator
// next
//hasNext
//hasPrevious -> untuk mengecek apakah ada data sebelumnya
//previous -> untuk kembali ke data sebelumnya
//nextIndex untuk memberitahu sisa jumlah setelahnya
//previousIndex -> untuk memberitahu jumlah index sebelumnya

fun main(){
    val makanan: List<String> = listOf("Papeda", "Cireng", "Nasi")
    val iterasiMakanan = makanan.listIterator()
    while(iterasiMakanan.hasNext()){
        println(iterasiMakanan.next())
    }

    while(iterasiMakanan.hasPrevious()){
        println(iterasiMakanan.previous())
    }
}