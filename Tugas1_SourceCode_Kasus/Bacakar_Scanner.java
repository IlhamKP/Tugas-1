/**
 *  NIM          : 13020240011
 *  Nama         : Ilham Khairudin Putra
 *  Hari/Tanggal : Jumat/3 April 2026
 *  Waktu        : 15.52
 */

import java.util.Scanner;

public class Bacakar_Scanner {

    public static void main(String[] args) {

        char cc;
        int bil;

        System.out.println("hello\n");
        System.out.println("Baca 1 Karakter : ");
        Scanner input = new Scanner(System.in);
        cc = input.next().charAt(0);
        System.out.println("Baca 1 Bilangan : ");
        bil = input.nextInt();

        System.out.println("Karakter yang dibaca : " + cc);
        System.out.println("Bilangan yang dibaca : " + bil);
        System.out.println("\nbye");
        
    }
}

