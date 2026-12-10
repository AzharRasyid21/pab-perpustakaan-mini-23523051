package id.uii.pab.perpustakaanmini.data

import id.uii.pab.perpustakaanmini.model.Book

// TODO T1: Isi daftar ini dengan minimal 5 book buatan Anda sendiri.
//  - Gunakan data class Book(id, title, author, year, synopsis).
//  - id unik, dimulai dari 1.
//  - year berisi tahun terbit, misalnya 2015.
//  - synopsis cukup satu kalimat.
//  Contoh format satu baris (jangan dipakai apa adanya):
//  Book(1, "Judul Buku", "Nama Penulis", 2015, "Sinopsis singkat buku."),
val dummyBooks: List<Book> = listOf(
    Book(1, "Laut Bercerita", "Leila S. Chudori", 2017, "Kisah perjuangan dan kehilangan para aktivis mahasiswa pada masa Orde Baru."),
    Book(2, "Sang Pemimpi", "Andrea Hirata", 2006, "Perjuangan dua pemuda desa di Belitung mengejar impian hingga ke Eropa."),
    Book(3, "Gadis Kretek", "Ratih Kumala", 2012, "Pencarian rahasia keluarga dan sejarah kretek di Indonesia."),
    Book(4, "Ronggeng Dukuh Paruk", "Ahmad Tohari", 1982, "Kisah penari tradisi dan konflik sosio-politik di Dukuh Paruk."),
    Book(5, "Tenggelamnya Kapal Van Der Wijck", "HAMKA", 1938, "Kisah cinta tragedy antara Zainuddin dan Hayati yang terhalang adat.")
)
