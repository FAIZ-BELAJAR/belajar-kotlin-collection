//Jadi Untuk mengambil sebagian element di colletion, selain menggunakan slice, kita juga bisa menggunakan operator take and drop

//function function di take&drop

//Take Operators
//take(n) mengambil collection diawal sejumlah n
//takeLast(n) mengambil collection diakhir sejumlah n
//takeWhile((T)-> Boolean) mengambil element dari awal selama kondisi bernilai true, jika dalse maka akan berhenti
//takeWhileLast((T)-> Boolean) sama seperti takeWhile, namun dimulai dari elemen akhir

//Drop Operators
//drop(n) menghapus collection diawal sejumlah n
//dropLast(n) menghapus collection di akhir sejumlah n
//dropWhile((T) -> Boolean) menghapus elemen dari awal selama kondisi bernilai true
//dropWhileLast((T) -> Boolean) menghapus elemen dari akhir selama kondisi bernilai true

fun main(){
    val chars = ('a'..'z').toList()
    println(chars.take(4))
}