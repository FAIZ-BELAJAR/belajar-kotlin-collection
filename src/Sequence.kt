//selain list, map, set di kotlin juga tedapat collection bernama sequence
//sequence sekilas sama dengan collection lain, namun berbeda cara kerjanya ketika kita menambahkan banyak operasi ke sequence
//collection lain, ketika kita menambahkan beberapa operasi, semua akan di eksekusi secara eager, setiap proses akan mengambalikan collection baru
//berbeda dengan sequence, sequence mengeksekusi semua operasi secara lazy, hanya akan di eksekusi jika dibutuhkan

fun main(){
    //bukan sequence
//    val words = "The quick brown fox jumps over te lazy dog".split(" ")
//    val lengthsList = words.filter {println("filter: $it"); it.length>3}.map { println("length: ${it.length}"); it.length }.take(4)
//    println("Lengths of first 4 words longer than 3 chars")
//    println(lengthsList)

    //ini sequence
    val words = "The quick brown fox jumps over te lazy dog".split(" ")
    val wordsSequence = words.asSequence()
    val lengthsList = wordsSequence.filter {println("filter: $it"); it.length>3}.map { println("length: ${it.length}"); it.length }.take(4)
    println("Lengths of first 4 words longer than 3 chars")
    println(lengthsList.toList())
}

//kapan menggunakan sequence?
//gunakan ketika :
//                Data collection Besar
//                Operasi collection kompleks dan banyak

//jangan gunakan ketika:
//                      Data collection tidak terlalu besar, karena ada overhead lazy object di Sequence
//                      Operasi yang dilakukan sederhana