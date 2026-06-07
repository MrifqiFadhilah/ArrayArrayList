package tugas;

import java.util.ArrayList;

public class KelasKuliah {
    // Menyimpan koleksi mahasiswa
    private ArrayList<mahasiswa> daftarMahasiswa;

    // Constructor untuk inisialisasi ArrayList
    public KelasKuliah() {
        this.daftarMahasiswa = new ArrayList<>();
    }

    // Method menambahkan mahasiswa baru
    public void tambahMahasiswa(mahasiswa mhs) {
        daftarMahasiswa.add(mhs);
    }

    // Method menghitung rata-rata nilai
    public double hitungRataRata() {
        if (daftarMahasiswa.isEmpty()) {
            return 0;
        }
        double total = 0;
        for (mahasiswa mhs : daftarMahasiswa) {
            total += mhs.getNilai();
        }
        return total / daftarMahasiswa.size();
    }

    // Method menghitung jumlah mahasiswa yang lulus
    public int jumlahLulus() {
        int hitung = 0;
        for (mahasiswa mhs : daftarMahasiswa) {
            if (mhs.lulus()) {
                hitung++;
            }
        }
        return hitung;
    }

    // Method menampilkan semua data mahasiswa beserta status
    public void tampilkanSemua() {
        System.out.println("--------------------------------------------------");
        System.out.printf("%-15s %-15s %-10s %-10s\n", "NPM", "Nama", "Nilai", "Status");
        System.out.println("--------------------------------------------------");
        for (mahasiswa mhs : daftarMahasiswa) {
            String status = mhs.lulus() ? "LULUS" : "TIDAK LULUS";
            System.out.printf("%-15s %-15s %-10.2f %-10s\n", mhs.getNpm(), mhs.getNama(), mhs.getNilai(), status);
        }
        System.out.println("--------------------------------------------------");
    }

    // Method tambahan untuk mengambil jumlah data terbaru
    public int getJumlahMahasiswa() {
        return daftarMahasiswa.size();
    }
}