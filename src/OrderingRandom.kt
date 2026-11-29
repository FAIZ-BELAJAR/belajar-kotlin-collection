//agak aneh cuma di kotlin ada fungsi untuk mengacak acak secara random urutan di dalam collection

//function function

//shuffled() -> membuat collection baru dengan posisi elemen random

fun main(){
    val numbers = (1..10).toList()
    println(numbers.shuffled())
}