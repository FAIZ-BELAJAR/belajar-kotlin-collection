//Transformasi Mapping digunakan untuk mengubah data ke data lain
//Mapping akan membutuhkan lambda function sebagai parameter, dan akan mengembalikan colletion hasil result lambda nya
//urutan collection baru hasil dari mapping adalah sama dengan urutan collection aslinya

//map(transform: (T) ->R) mengubah collection menjadi collection baru sesuai lamda transform
//mapIndexed(transform: (index, T) -> R) Mengubah collecton menjadi collection baru, dengan tambahan parameter index
//mapNotNull(transform: (T) -> R) sama seperti map(), namun menghiraukan hasil null
//mapIndexedNotNull(transform: (index, T) ->R) akan  sama seperti map index namun mengabaikan hasil null

//Zipping juga bagian dari transformations, zipping adalah operasi untuk menggabungkan 2 buah collections
//zip(collection, menggabungkan dua collection akan mereturn Pair<T1, T2>
//zip(collection, transform: (T1, T2) -> R) menggabungkan dua collection dengan lambda transform sehingga menghasilkan collection baru dari result lambda transform

//Association, association adalah operasi transofmrasi dari collection menjadi map
//dalam beberapa operasi association, elemen hasil bisa menjadi key atau value

//associate((T) -> Pair<K, V>) merubah collection T menjadi Map<K, V>
//associate With(T -> V) merubah collection T menjadi Map<T, V>
//associateBy<T -> K) merubah collection T menjadi Map

//Flattening, Flattening adalah proses mengubah nested Collection menjadi flat(tak ada nested lagi)
//flatten() mengubah nested collection menjadi flat collection
//flatMap((T) -> R) mengubah collection T menjadi flat collection R
class Member(val nama: String, val urut: List<String>){}
fun main(){

    val list1: List<String> = listOf("Faiz", "Hannan", "Hakim")
    val list2: List<String> = list1.map {i -> i.uppercase()}
    val list3: MutableList<String> = mutableListOf()
    list3.addAll(list2.mapIndexed { i, v -> "$i, ke $v"  })
    println(list3)

    val list4: List<Pair<String, String>> = list1.zip(list3)

    for (l in list4){
        println("${l.first} berhubungan dengan ${l.second}")
    }

    val list5 : Map<Int, String> = list1.associate { Pair(it.length, it) }
    println(list5)

    val list6 : Map<Int, String> = list2.associateBy { it.length }
    println(list6)

    val listDalamList: List<List<String>> = listOf(listOf("Faiz", "Hannan", "Hakim"), listOf("Makanan", "Minuman", "Asepan"))
    val flattenList: List<String> = listDalamList.flatten()
    val members: List<Member> = listOf(Member("Anancuy", listOf("1")), Member("Bahri", listOf("2")))
    val flattenMap: List<String> =  members.flatMap { it.urut }
    println(flattenList)
    println(flattenMap)


}

