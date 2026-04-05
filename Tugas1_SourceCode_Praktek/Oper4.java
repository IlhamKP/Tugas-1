/**
 *  NIM          : 13020240011
 *  Nama         : Ilham Khairudin Putra
 *  Hari/Tanggal : Minggu/5 April 2026
 *  Waktu        : 01.18
 */


//Operator terner
public class Oper4 {

    public static void main(String[] args) {

        //Kamus
        int i = 0; //perhatikan int i,j = 0 bukan seperti ini
        int j = 0;

        char c = 8; 
        char d = 10;
        
        int e = (((int) c > (int) d) ? c: d);
        int k = ((i>j) ? i: j);

        //Algoritma
        System.out.println("Nilai e = "+ e);
        System.out.println("\nNilai k = "+ k);
        i = 2;
        j = 3;
        k = ((i++ > j++) ? i: j );
        System.out.println("\nNilai k = "+ k);
    }
}