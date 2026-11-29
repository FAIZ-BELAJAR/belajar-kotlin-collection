//jika kita ingin membuat aggregate secara manusial kia bisa menggunakan operator fold dan reduce
//fold dan reduce merupakan operasi yang dilakukan pada elemen elemen yang ada di collection secara iterasi sequential dan mengembalikan hasil
//hasil dari fold dan reduce akan digunakan untuk iterasi selanjutnya

//function function
//reduce((R, T) -> R):R pada iterasi pertama, R adalah element pertama, T dalah element selanjutnya iterasi selanjutnya, R adalah hasil dari iterasi sebelumnya
//fold(R, (R, T) -> R): R fold sama dengan reduce, yang membedakan adalah fold memiliki inisial value R yang bisa kita masukan secara manual

fun main(){
    val numbers = (1..100 step 2).toList()
    val max = numbers.fold(1){angkasi, angkase ->
        if (angkasi < angkase){
            angkase
        }
        else {
            angkasi
        }
    }

    val min = numbers.fold(1){angkasi, angkase ->
        if (angkasi > angkase){
            angkase
        } else {
            angkasi
        }
    }

    println(max)
    println(min)
}