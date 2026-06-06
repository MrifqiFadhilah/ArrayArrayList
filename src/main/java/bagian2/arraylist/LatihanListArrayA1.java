package bagian2.arraylist;
import java.util.ArrayList;

public class LatihanListArrayA1 {
    public static void main(String[] args) {
        
        ArrayList<String> barang = new ArrayList<>();
        
        barang.add("Baju");
        barang.add("Celana");
        barang.add("Sepatu");
        barang.add("Sandal");
        
        barang.remove(1);
        //hapus barang ke 2
        System.out.println("Daftar Barang ada:");
        for (String item : barang){
            System.out.println(item);
        }
        
        System.out.println("Jumlah Barang Item = " + barang.size());
    }
    
}
