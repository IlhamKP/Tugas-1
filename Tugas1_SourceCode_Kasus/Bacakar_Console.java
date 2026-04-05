/**
 *  NIM          : 13020240011
 *  Nama         : Ilham Khairudin Putra
 *  Hari/Tanggal : Jumat/3 April 2026
 *  Waktu        : 15.55
 */

import java.io.*;


public class Bacakar_Console {

    public static void main(String[] args) {
        char c;
        int bil;

        System.out.println("hello \n");

        Console input = System.console();

        System.out.println("Baca 1 Karakter : ");
        c = input.readLine().charAt(0);

        System.out.println("Baca 1 Bilangan : ");
        bil = Integer.parseInt(input.readLine());

        System.out.println("Karakter yang dibaca : " + c);
        System.out.println("Bilangan yang dibaca : " + bil);
        System.out.println("\nbye");  
    }

}