//kotlin juga mendukung operasi untuk mengambil element secara random di dalam collection

//random() Mengambil element secara random

fun main(){
    val range = (1..100).toList()
    println(range.random())
}