//MutableSet adalah collection seperti set yang bisa diubah selama program berjalan
//Mutable Set mewarisi function function dari Set juga Mutable Set memiliki function tambahan
//add untuk menambah data ke dalam mutableset
//remove untuk menghapus data di dalam mutableset
//addAll untuk menambah data dari suatu collection baik list atau set ke dalam mutableset
//removeAll untuk menghapus data yang tedapat pada suatu collection di dalam mutableset
//retainall
//iterator
//clear untuk membersihkan seluruhnya

data class Informasi(val Gagal: String, val Berhasil: String): Throwable(Gagal){}
class Pegawai(val nama: String, val lulus: Boolean){
    override fun hashCode(): Int {
        return this.nama.hashCode() + this.lulus.hashCode()
    }
    override fun equals(other: Any?): Boolean = when(other) {
        is Pegawai -> {
            if (this.nama == other.nama && this.lulus == other.lulus){
                true
            } else {
                false
            }
        }
        else -> false
    }

    fun seleksi(): Informasi{
        if (this.lulus){
         throw Informasi("", "Berhasil")
        } else {
            throw Informasi("Gagal men", "Kaga")
        }
    }

}

fun main(){
    val Jekih = Pegawai("Jeki", false)
    val recordPegawai: MutableSet<Pegawai> = mutableSetOf(Pegawai("Mantap", false), Jekih)
    val recordListPengguna: Set<Pegawai> = setOf(Pegawai("Chiy", false), Pegawai("Makanan", true), Pegawai("Asik", true))
    recordPegawai.addAll(recordListPengguna)
    for (p in recordPegawai){
        try {
            p.seleksi()
        }catch (error: Throwable) {
            when(error){
                is Informasi -> {
                    if(error.Gagal == ""){
                        println("Selemat ${p.nama} kamu lulus")
                    } else {
                        println("sayang sekali ${p.nama} kamu tidak lulus")
                    }
                }
                else ->println("tak diketahui")
            }
        } finally {
            println("inspeksi untuk pegawai ${p.nama} selesai")
        }
    }

}
