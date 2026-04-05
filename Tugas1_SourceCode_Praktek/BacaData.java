/**
 *  NIM          : 13020240011
 *  Nama         : Ilham Khairudin Putra
 *  Hari/Tanggal : Rabu/1 April 2026
 *  Waktu        : 15.22
 */

import java.util.Scanner;

/* contoh membaca integer menggunakan class scanner */

public class BacaData {

    public static void main(String[] args){

    /*Kamus */
    int a;
    Scanner masukan;

    /*Program*/
    System.out.println("Contoh membaca dan menulis, ketik nilai integer : \n");

    masukan = new Scanner(System.in);
    
    a = masukan.nextInt(); 
     /*Coba Ketik : masukan.nextInt(); Apa akibatnya ? */
    /* Nilai tidak Terbaca  */
    System.out.println("Nilai yang dibaca : " + a);

    }
}