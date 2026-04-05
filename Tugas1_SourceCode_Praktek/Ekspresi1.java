/**
 *  NIM          : 13020240011
 *  Nama         : Ilham Khairudin Putra
 *  Hari/Tanggal : Minggu/5 April 2026
 *  Waktu        : 00.34
 * 
 */

public class Ekspresi1 {

    public static void main(String[] args) {

        //Kamus
        int x = 1;
        int y = 2;
        float fx;
        float fy;

        //Algoritma
        System.out.print ("x/y (format integer) = "+ x/y);
        System.out.print ("\nx/y (format float) = "+ x/y);

        //Supaya Hasilnya tidak nol
        fx = x;
        fy = y;

        System.out.print ("\nx/y (format integer) = "+ fx/fy);
        System.out.print ("\nx/y (format float) = "+ fx/fy);

        //casting
        System.out.print("\nfloat (x) / float (y) (format integer) = "+ (float)x/(float)y);
        System.out.print("\nfloat (x) / float (y) (format float) = "+ (float)x/(float)y);

        x = 10;
        y = 3;

        System.out.print ("\nx/y (format integer) = "+ x/y);
        System.out.print ("\nx/y (format float) = "+ x/y);


    }
}