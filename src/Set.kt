//Set adalah collection yang datanya harus unik dan tidak pasti berutut
//berbeda dengan List atau MutableList dimana di List maupun MutableLust boleh boleh saja ada 2 data yang sama
//saat kita memasukan data duplicate ke set, maka data hanya akan disimpan satu, data duplicarenya tidak akan ditambahkan ke dalam set
//set sangat cocok untuk menyimpan data yang emang unik, tidak boleh sama
//set menggunakan funciton hashCode( dan equals( untuk membandingkan apakah sebuah object sama atau tidak, jika hashCode dan equals nya sama, maka dianggap data tersebut duplicate dan tidak akan diterima oleh set

//dan ini adalah list function di set
//size untuk mengecek ukuran size
//isEmpty untuk mengecek apakah set kosong
//contains untuk mengecek apakah size mengandung suatu elemen
// iterator
//containsAll untu menlihat apakah dia mengandung full data sebuah set

class Person(val name: String){
    override fun hashCode(): Int {
        return name.hashCode()
    }

    override fun equals(other: Any?): Boolean = when(other){
        is Person -> name == other.name
        else -> false
    }
} // jika ingin melakukan set untuk sebuah class wajib mengoverride fungsi hashCode dan equals

class Umur(val umurnya: Int) {
    override fun hashCode(): Int {
        return this.umurnya.hashCode()
    }
    override fun equals(other: Any?): Boolean = when(other){
        is Umur -> {if (this.umurnya != other.umurnya){
            false
        } else {
            true
        }}
        else -> false
    }
}

fun main(){
    val setnihNama: Set<Person> = setOf(Person("Faiz"), Person("Celek"), Person(")Kota"), Person("Faiz"))
    println(setnihNama.size)
    println(setnihNama.contains(Person("Faiz")))

    val setnihUmur: Set<Umur> = setOf(Umur(15), Umur(30), Umur(40), Umur(15))
    println(setnihUmur.size)
    println(setnihUmur.contains(Umur(40)))
}
