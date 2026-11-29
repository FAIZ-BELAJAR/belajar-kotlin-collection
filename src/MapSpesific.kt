//di kotlin juga terdapat operasi yang khusus untuk map

//function function

//getOrElse
//getValue mengambil value sesuai key, atau throw exception
//filter((Entry<K,V>) -> Boolean) filter sesuai kondisi
//filterValues((V) -> Boolean) filter dengan kondisi value

fun main(){
    val map: Map<String, String> = mapOf(Pair("Faiz", "Hannan"), Pair("Anjay", "Hurinjay"), Pair("Guji", ""))
    println(map.getValue("Faiz"))
    println(map.getOrElse("Faizjb"){"Faiz"})
    println(map.filter { entri -> !entri.value.isBlank()})
    println(map.filterValues { value -> value != "Hannan" })
}

