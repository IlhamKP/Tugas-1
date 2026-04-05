/**
 *  NIM          : 13020240011
 *  Nama         : Ilham Khairudin Putra
 *  Hari/Tanggal : Rabu/1 April 2026
 *  Waktu        : 15.36
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

//import javax.swing;

public class Bacakar {

    public static void main(String[] args) throws IOException{
        //kamus
        char cc;
        int bil;

        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader dataIn = new BufferedReader(isr);

        //atau

        //BufferedReader dataIn = new BufferedReader (new InputStreamReader(System.in));

        //Algoritma

        System.out.println("Hello\n");
        System.out.println("baca 1 karakter : ");

        //perintah baca karakter cc
        cc = dataIn.readLine().charAt(0);
        System.out.println("baca 1 bilangan : ");

        //perintah baca bil
        bil = Integer.parseInt(dataIn.readLine());

        //String kar = JOptionPane.showInputDialog("Karakter 1 : ");
        //System.out.println(kar);

        //JOptionPane.showMessageDialog(null,"Hello");

        System.out.println(cc + "\n" +bil+ "\n");
        System.out.println("Bye \n");

        //Tambahkan program membaca/input data menggunakan class scanner, class consol dan
        //class JOptionPane
    }
}