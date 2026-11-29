//MAP(atau dictionary), adalah collection yang berbentuk key-value, dimana key berperan sebagai index
//key harus unik, jika kita menggunakan key  yang sama, maka data sebelumnya akan di replace oleh data yang baru
//tipe data key bisa menggunakan tie data apapun sesuai yang kita inginkan

//function fnction di mao
//size
//isEmpty
//containsKey -> apakah mengandung key yang memiliki konten yang sama
//containsValue -> apakah ada value yang mengandung yang sama dengan input
//get untuk mengambil data sesuai key
//getOrDefault
//keys -> untuk ngeliat total key yang ada
//values -> untuk melihat total values yang ada
//Entry ->


//salah satu hal yang biasa dilakukan dalam membuat program adalah, menyimpan vale properties di Map
//kadang ini dilakukan ketika parsing data JSONatau hal hal dinamis lain nya
//dalam keadaan seperti ini, kita bisa melakukan delegate properties di Map


//sebelumnya kita telah belajar destructuring declaration
//map menyimpan datanya dalam Entry<K,V) dimana Entry memiliki funciton component1() untuk mendapaykan key
//dan component2() untuk mendapatkan value
//hal ini jadi memungkinkan kita melakukan destructuting di entry map
class Applicaton(map: Map<String, Any>){
    val name: String by map
    val version: Int by map
}

fun main(){
    val map: Map<String, String> = mapOf(
        Pair("Faiz", "Hannan"),
        Pair("Eko", "Kurniawan"),
        Pair("Odading", "Mang oleh")
    )

    for (m in map){
        println(m.key)
        println(m.value)
    }

    for ((kunci, nama) in map){ //cara destructuring
        println("$kunci dengan nama: $nama")
    }
    val application = Applicaton(mapOf(Pair("name", "Faiz"), Pair("version", 23)))
    try {
        println(application.name)
        println(application.version)
    } catch (error: Throwable){
        println(error.message + "gagallcokkk")
    } finally {
        println("aplikasi berhasil")
    }

    val mapDestructuring: Map<String, String> = mapOf("a" to "Faiz", "b" to "Anjay", "c" to "Kanjut")

//    bisa begini
    for ((key, name) in mapDestructuring){
        println("$key : $name")
    }

//    bisa juga begini
    mapDestructuring.forEach { (key, value) -> println("$key : $value") }

//    bisa juga begini
    mapDestructuring.forEach { mapnya -> println("${mapnya.component1()} : ${mapnya.component2()}") }
}