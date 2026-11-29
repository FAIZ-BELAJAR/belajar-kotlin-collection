//Windowed adalah operasi untuk mendapatkan semua kemungkinan collection sesuai dengan range yang telah ditentukan

//windowed(size, step, partialWindow) Mengambil semua kemungkinan collection sebesar size, dilanjut dengan step, dan diakhiri dengan partialWindow
//windowed(size, step, partialWindow, transform) sama seperti windowed, namun hasil collection di transform

fun main(){
    val range =(1..10).toList()
    println(range.windowed(3, 1, false))
    println(range.windowed(3, 1, true))
    println(range.windowed(3, 1, false) {it.size})
    println(range.windowed(3, 1, true) {angka ->
        if (angka.size == 3){
            "Kocak"
        } else {
            "B aja"
        }
    })
}