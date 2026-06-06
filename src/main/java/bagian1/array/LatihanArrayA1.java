package bagian1.array;

public class LatihanArrayA1 {
    public static void main (String[] args){
        //Array Block suhu
        double[] suhu = {30.5, 25.5, 21.8, 10.3, 17.4};
        double tertinggi = suhu [0];
        double terendah = suhu[0];
        
        for (int i = 1; i < suhu.length; i++) {
        if(suhu[i] > tertinggi) {
            tertinggi = suhu[i];
        }
        if(suhu[i] < terendah){
            terendah = suhu [i];
        }
    }
    System.out.println("Suhu Tertinggi =" + tertinggi);
    System.out.println("Suhu Terendah =" + terendah);
  }
}
