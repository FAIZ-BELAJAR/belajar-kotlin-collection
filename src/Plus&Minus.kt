//di Kotlin ada operator extension functino plus dan minus untuk collection
//parmeter pertama adalah collection, dan parameter selanjutnya bisa collection atau element, dan akan menghasilkan collection baru

//function di plus dan minus collection
//plus(element) -> membuat collection baru dengan menambahkan element
//plus(collection) -> membuat collection baru dengan menambahkan collection
//minus(element) -> membuat collection baru dengan menghapus element
//minus(collection) -> membuat collection baru dengan menghapus collection


fun main(){
    val list1: List<String> = listOf("Faiz", "Hannan", "Hakim")
    val list2 = list1.plus("Programmer")
    val list3: List<String> = list1.plus(list2)
    println(list3)

    println(list2)

    val listsatu = list3.minus(list2)
    println(listsatu)

    val map1: Map<String, String> = mapOf(Pair("A", "Akmal"), Pair("B", "Ical"))
    val map3 = map1.plus(Pair("C", "Jhaka"))

    println(map3)

    val map4 = map3.minus("B")

    println(map4)
}