//kotlin sudah menyediakan berbagai macam operation yang bisa kita lakukan di collection
//sebelumnya kita sudah bahas banyak sekali operasi yang tersedia sebagai function bawaan collection
//kotlin juga menyediakan operation tambahan berupa extension function
//collection operations berupa extension function selalu menghasilkan collection baru(pass by value), tanpa mengubah data di collection aslinya
//oleh karena itu, collection operations di kotlin sangat aman ketika dilakukan karena tidak akan mengubah collection aslinya

//Jenis Operations

//Transformation, melakukan transformasi terhadap collection
//Filtering, melakukan filtering atau seleksi terhadap collection
//plus and minus operator, operasi + dan - terhadap colections
//Grouping, melakukan pemisahan dalam droup terhadap collection
//Retrieving collection parts, mengambil sebagian data di collection
//retrieving single element, mengambil satu data di collection
//Ordering, melakukan pengurutan data di collection
//Aggregate operations, melakukan agregasi terhadap data yang ada di collection
//mungkin akan ribet jika dijelaskan semua disini bisa saja mengunjungi web kotlin

fun main(){
    val listAnakPintar: List<String> = listOf("Faiz", "Hannan", "Hakim")
    val copyAnakPintar: List<String> = listAnakPintar
    listAnakPintar.forEach { nama -> println(nama) }

    listAnakPintar.forEachIndexed { urutan, nama ->
        println("$nama urutan: $urutan")
        println("mantap lah lu $nama")
     }
}