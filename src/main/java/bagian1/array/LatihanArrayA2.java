package bagian1.array;


public class LatihanArrayA2 {
    public static void main (String[] args){   
        String[] hari = {"Senin","Selesa","Rabu","Kamis","Jumat"};
        
        System.out.println("Hari lebih dari 5 huruf:");
        // hasil keluar selasa
        for (int i = 0; i < hari.length; i++) {
            if (hari[i].length() > 5) {
                System.out.println(hari[i]);
            }
        }

    }  
}
