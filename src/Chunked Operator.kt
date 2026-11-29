//Chunked adalah operasi untuk memotong collection menjadi beberapa collection

//function di chunked
//chunked(n): List<List<T>> = memotong collection menjadi beberapa collection dengan jumlah data n
//chunked(n, (List<T>) -> R): List<R> memotong collection menjadi beberapa lalu collection dengan jumlah data n, lalu melakukan transformasi List<T> menjadi R, sehingga menghasilkan List<R>

fun main(){
    val range = (1..100).toList()
    val list1 = range.chunked(10)
    println(list1)
    val lamdList: (List<Int>) -> Int = fun(l: List<Int>):Int {
        var total = 0
        for(n in l){
            total+=n
        }
        return total
    }

    val list2 = range.chunked(10, {list -> lamdList(list)})
    println(list2)
}