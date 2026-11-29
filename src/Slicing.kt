//Slicing/Slice adalah operator yang digunakan untuk mengambil sebagian element yang ada di collection yang sesuai dengan parameter

//function di slice

//slice(range) mengambil sebagian element yang ada di collection sesuai dengan index range

fun main(){
    val list1 = (0..100).toList()
    println(list1)
    val list2 = list1.slice(0..40 step 4)

    println(list2)
    
}