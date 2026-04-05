/**
 *  NIM          : 13020240011
 *  Nama         : Ilham Khairudin Putra
 *  Hari/Tanggal : Minggu/5 April 2026
 *  Waktu        : 01.01
 */

//pemakaian beberapa operator terhadap RELATIONAL DAN bit
public class Oper2 {

    public static void main(String[] args) {

        //Kamus
        char i, j;

        //Algoritma
        i = 3;      //00000011 dalam biner
        j = 4;      //00000100 dalam biner

        System.out.println("i = "+ (int) i);
        System.out.println("j = "+ (int) j);
        System.out.println("i & j = "+ (i & j)); //0 : 00000000 dalam biner
        System.out.println("i | j = "+ (i | j)); //7 : 00000111 dalam biner
        System.out.println("i ^ j = "+ (i ^ j)); //7 : 00000111 biner ingat!!! operator "^" pada bahasa java bukan sebagai pangkat
        
        System.out.println(Math.pow(i,j)); //Class Math memiliki method pow (a,b) untuk pemangkatan
        System.out.println("~i = "+ ~i); //-4 : 11111100 dalam biner

    }
}