//Pair adalah representasi dari data yang berpasangan pair adalah 2 data yang yang saling berkesinambungan
//di map, pair digunakan sebagai data map ketika pertama kali map dibuat
//dan sebelum masuk ke materi map wajib sudah paham dahulu dengan konsep pair

fun main(){
    val Nilai: MutableList<Pair<String, Int>> = mutableListOf((Pair<String, Int>("Makanan", 1983)))
    val Hubungan: Pair<String, String> = Pair("Faiz", "Nadia")
    val Energi: Pair<String, String> = "Makanan" to "Minuman" // begini jga bisa
    println("one day ${Hubungan.first} akan menemui ${Hubungan.second} insyaallah")
    println("manusia butuh ${Energi.first} dan ${Energi.second}")
}