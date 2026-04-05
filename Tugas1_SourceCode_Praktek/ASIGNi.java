/**
 *  NIM          : 13020240011
 *  Nama         : Ilham Khairudin Putra
 *  Hari/Tanggal : Rabu/1 April 2026
 *  Waktu        : 12.16
 */


/*Deskripsi :
Program ini berisi contoh sederhana untuk mendefinisikan
variabel=variabel bilangan bulat (short int, int, long int),
karakter, bilangan riil. 
 */
public class ASIGNi {

    public static void main(String [] args){

        /*Kamus*/
        short ks = 1;
        int ki = 1;
        long kl = 10000;
        char c = 65; /* inisialisasi karakter dengan integer */

        char cl = 'Z'; /* inisisalisasi karakter dengan karakter */
        double x = 50.2f;
        float y = 50.2f;

        /*Algoritma */

        /* Penulisan karakter sebagai karakter */
        System.out.println("Karakter = "+ c);
        System.out.println("Karakter = "+ cl);

        /* Penulisan karakter sebagai integerbagai integer */
        System.out.println("Karakter = " + c);
        System.out.println("Karakter = " + cl);
    

        System.out.println("Bilangan integer (short) = "+ ks);
        System.out.println("\t(int) = "+ ki);
        System.out.println("\t(long) = "+ kl);
        System.out.println("Bilangan Real x = "+ x);
        System.out.println("Bilangan Real y = "+ y);
    }
}