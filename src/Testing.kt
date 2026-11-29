//Testing adalah sedikit lanjutan dari filtering yang bisa digunakan untuk mengecek isi data dari collection
//hasil dari filtering testing adalah boolean, dimana true jika sesuai kondisi dan false jika tidak sesuai kondisi

//function dlam testing filter
//any((T) -> Boolean): Boolean mengecek apakah minimal ada satu data sesuai dengan kondisi
//none((T) -> Boolean): Boolean mengecek apakah tidak ada satupun data sesuai dengan kondisi
//all((T) -> Boolean): Boolean mengecek apakah semua data sesuai dengan kondisi
//any() apakah collection memiliki data
//none() apakah collection tidak punya data


fun main(){
    val list = listOf("Faiz", "Hannan", "Hakim")
    println(list.any{nama -> nama.length > 5 })
    println(list.none{nama -> nama.contains("F")})
    println(list.all{ nama -> nama.contains("a")})
}