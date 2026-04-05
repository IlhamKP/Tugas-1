/**
 *  NIM          : 13020240011
 *  Nama         : Ilham Khairudin Putra
 *  Hari/Tanggal : Sabtu/4 April 2026
 *  Waktu        : 10.42
 */

//Casting menggunakan tipe data class
public class Casting2 {

    public static void main(String[] args) {

        int a = 8, b = 9;
        float d = 2.f, e = 3.2f;
        char g = '5';
        double k = 3.14;
        String n = "67", m = "45", l = "100";

        a = Integer.parseInt(n); // Konversi String ke integer 
        k = Double.parseDouble(l); // Konversi String ke double
        d = Float.parseFloat(m); // Konversi String ke float
        System.out.println("a : " + a + "\nk : " + k + "\nd : " + d);

        n = String.valueOf(b); // Konversi integer ke String
        m = String.valueOf(g); // Konversi karakter ke String
        l = String.valueOf(e); // Konversi float ke String
        System.out.println("n : " + n + "\nm : " + m + "\nl : " + l);

        k = Double.valueOf(a).intValue(); // Konversi integer ke double
        double c = Integer.valueOf(b).doubleValue();

        System.out.println("k : " + k + "\nc : " + c + "\nl : " + l);

    }
}