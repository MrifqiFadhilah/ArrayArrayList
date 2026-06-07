package bagian2.arraylist;
import java.util.ArrayList;

public class LatihanListArrayA3 {
        public static void main (String[] args) {
        
        ArrayList<String> nama = new ArrayList<>();
        
        nama.add("Arti");
        nama.add("Badi");
        nama.add("Duka");
        nama.add("Adika");
        nama.add("Gado");
        nama.add("Ardi");
        System.out.println("Nama Awal Dengan A =");
        
        for (String n : nama){
            if (n.startsWith("A")){
                System.out.println(n);
            }
        }
   }      
}
