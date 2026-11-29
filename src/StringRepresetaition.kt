//String Representations adalah operasi transformasi untuk mengubah collection menjadi string
//joinToString(separator, prefix, suffix) mengubah collection menjadi string dengan separator prefix dan suffix
//joinToString(separator, prefix, suffix, transform) mengubah collection menjadi string dengan sepaarator, prefix dan suffix, namun akan diubah dalam transform terlebih dahulu
//joinTo(Appendable, separator, prefix, suffix, transform) sama seperti joinToString, namun string ditambahkan ke Appendable

fun main(){
    val names = listOf("Faiz", "Hannan", "Hakim")
    println(names.joinToString(" ", "|", "|"))
    println(names.joinToString(" ", "", ""){"Item $it"})

}