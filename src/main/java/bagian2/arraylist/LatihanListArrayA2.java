package bagian2.arraylist;
import java.util.ArrayList;

public class LatihanListArrayA2 {
        public static void main (String[] args) {
        
        ArrayList<Integer> angka = new ArrayList<>();
        
        angka.add(12);
        angka.add(20);
        angka.add(10);
        angka.add(5);
        angka.add(24);
        
        int terbesar = angka.get(0);
        
        for(int i = 1; i < angka.size(); i ++){
            if (angka.get(i) > terbesar) {
                terbesar = angka.get(i);
            }
        }
        
        //hapus barang ke 2
        System.out.println("Angka terbesar yaitu = " + terbesar);
        }
}
