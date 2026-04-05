/**
 *  NIM          : 13020240011
 *  Nama         : Ilham Khairudin Putra
 *  Hari/Tanggal : Minggu/5 April 2026
 *  Waktu        : 01.24
 */

public class Oprator {

    public static void main(String[] args) {

        //Kamus
        boolean Booll, Bool2, TF;
        int i, j, hsl;
        float x, y, res;

        //Algoritma
        System.out.println("\nSilahkan baca teksnya dan tambahkan perintah program di bawah ini untuk menampilkan output program\n");

        Booll =true;
        Bool2 = false;

        TF = Booll && Bool2; //Boolean AND
        System.out.println(Booll && Bool2);
        TF = Booll || Bool2; //Boolean OR
        System.out.println(Booll || Bool2);
        TF = ! Booll; //NOT
        System.out.println(! Booll);
        TF = Booll ^ Bool2; //XOR
        System.out.println(Booll ^ Bool2);

        //operasi numerik
        i = 5; 
        j = 2;
        System.out.println("\nOperasi Numerik");
        hsl = i + j;
        System.out.println("i + j = " + hsl);
        hsl = i - j;
        System.out.println("i - j = " + hsl);
        hsl = i / j;
        System.out.println("i / j = " + hsl);
        hsl = i * j;
        System.out.println("i * j = " + hsl);
        hsl = i /j; //pembagian bulat
        System.out.println("i / j = " + hsl);
        hsl = i%j; //sisa modulo
        System.out.println("i % j = " + hsl);


        //operasi numerik 
        x = 5; 
        y = 5;
        System.out.println("\nOperasi Numerik");
        res = x + y;
        System.out.println("x + y = " + res);
        res = x - y;
        System.out.println("x - y = " + res);
        res = x / y;
        System.out.println("x / y = " + res);
        res = x * y;
        System.out.println("x * y = " + res);

        //operasi relasional numerik
        System.out.println("\nOperasi Relasional Numerik");
        TF = (i == j);
        System.out.println("i == j: " + TF);
        TF = (i != j);
        System.out.println("i != j: " + TF);
        TF = (i < j);
        System.out.println("i < j: " + TF);
        TF = (i > j);
        System.out.println("i > j: " + TF);
        TF = (i <= j);
        System.out.println("i <= j: " + TF);
        TF = (i >= j);
        System.out.println("i >= j: " + TF);

        //operasi relasional numerik
        System.out.println("\nOperasi Relasional Numerik");
        TF = (x != y);
        System.out.println("x != y: " + TF);
        TF = (x < y);
        System.out.println("x < y: " + TF);
        TF = (x > y);
        System.out.println("x > y: " + TF);
        TF = (x <= y);
        System.out.println("x <= y: " + TF);
        TF = (x >= y);
        System.out.println("x >= y: " + TF);

    }
}