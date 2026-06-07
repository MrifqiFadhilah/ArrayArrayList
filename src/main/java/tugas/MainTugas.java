package tugas;

public class MainTugas {
    public static void main(String[] args) {
        
        //daftar nama mata kuliah dalam array String ukuran tetap
        String[] mataKuliah = {"Pemrograman Berorientasi Objek", "Basis Data", "Struktur Data"};
        
        System.out.println("=== DAFTAR MATA KULIAH ===");
        for (int i = 0; i < mataKuliah.length; i++) {
            System.out.println((i + 1) + ". " + mataKuliah[i]);
        }
        System.out.println();

        // objek KelasKuliah dan menambah minimal 5 objek Mahasiswa
        KelasKuliah kelas = new KelasKuliah();
        
        kelas.tambahMahasiswa(new mahasiswa("Budi", "2023001", 85.5));
        kelas.tambahMahasiswa(new mahasiswa("Siti", "2023002", 58.0));
        kelas.tambahMahasiswa(new mahasiswa("Andi", "2023003", 72.0));
        kelas.tambahMahasiswa(new mahasiswa("Rani", "2023004", 45.0));
        kelas.tambahMahasiswa(new mahasiswa("Irfan", "2023005", 90.0));

        // Menampilkan data awal mahasiswa
        System.out.println("=== DATA MAHASISWA AWAL ===");
        kelas.tampilkanSemua();

        //rata-rata nilai dan jumlah mahasiswa yang lulus
        System.out.printf("Rata-rata Nilai Kelas : %.2f\n", kelas.hitungRataRata());
        System.out.println("Jumlah Mahasiswa Lulus: " + kelas.jumlahLulus() + " orang");
        System.out.println();

        //satu objek Mahasiswa baru ke dalam koleksi
        System.out.println("... Menambahkan 1 mahasiswa baru ...");
        kelas.tambahMahasiswa(new mahasiswa("Dewi", "2023006", 65.5));
        
        //kembali jumlah data terbaru beserta tabelnya
        System.out.println("Jumlah Data Mahasiswa Terbaru: " + kelas.getJumlahMahasiswa() + " orang");
        kelas.tampilkanSemua();
    }
}