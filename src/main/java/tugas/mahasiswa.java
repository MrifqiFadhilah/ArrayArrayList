package tugas;

public class mahasiswa {
    private String nama;
    private String npm;
    private double nilai;


// constrictor
    public mahasiswa(String nama, String npm, double nilai) {
    this.nama = nama;
        this.npm = npm;
        this.nilai = nilai;
    }

// Gettr nama,npm,nilai
    public String getNama() {
        return nama;
    }

    public String getNpm(){
        return npm;
    }
    
    public double getNilai(){
        return nilai;
    }

// Method cek jika nilai lebih dari 60
    public boolean lulus() {
        return this.nilai >= 60;
    }
}