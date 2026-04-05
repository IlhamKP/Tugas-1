/**
 *  NIM          : 13020240011
 *  Nama         : Ilham Khairudin Putra
 *  Hari/Tanggal : Sabtu/4 April 2026
 *  Waktu        : 10:20
 */

import javax.swing.*;

public class Bacakar_JOptionPane {

    public static void main (String[] args){
        
        char c;
        int bil;
    
        System.out.println("hello \n");

        c = JOptionPane.showInputDialog("Baca 1 karakter : ").charAt(0);
        bil = Integer.parseInt(JOptionPane.showInputDialog("Baca 1 bilangan : "));

        System.out.println("Karakter yang dimasukkan: " + c);
        System.out.println("Bilangan yang dimasukkan: " + bil);
        System.out.println("\nbye");
    }
}