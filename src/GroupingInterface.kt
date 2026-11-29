//sebelumnya kita sudah bahas tentang operasi grouping, salah satunya adalah groupingBy yang menghasilkan object dari interface grouping
//nah hasil dari interface grouping itu bisa di lakukan agregari lagi

//function function
//eachCount menghitung jumlah data di tiap group
//reduce dan fold
//aggregate(key: K, accumulator: R?,element: T, first: Boolean) operasi aggregate data di tiap group, dimana jika data pertama amana paramter first bernila true, dan accumulator akan bernilai null

fun main(){
    val list1 = listOf("A", "A", "A", "b", "b", "b", "c", "c")
    val grouping = list1.groupingBy { huruf -> huruf }
    println(grouping.eachCount())
    println(grouping.aggregate { key, accumulator: String?, element, first ->
        if (first) element
        else accumulator + element
    })
}