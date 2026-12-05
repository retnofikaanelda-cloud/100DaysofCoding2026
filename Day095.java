package Day095;
import java.util.Scanner;
public class day095 {
    static int penjumlahan(int a, int b) {
        return a + b; }
    static int pengurangan(int a, int b) {
        return a - b; }
    static int perkalian(int a, int b) {
        return a * b; }
    static double pembagian(int a, int b) {
        return (double) a / b; }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int bil1, bil2;
        System.out.print("Masukkan bilangan pertama: ");
        bil1 = input.nextInt();
        System.out.print("Masukkan bilangan kedua: ");
        bil2 = input.nextInt();
        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.println("Penjumlahan : " + penjumlahan(bil1, bil2));
        System.out.println("Pengurangan : " + pengurangan(bil1, bil2));
        System.out.println("Perkalian   : " + perkalian(bil1, bil2));
        if (bil2 != 0) {
            System.out.println("Pembagian   : " + pembagian(bil1, bil2));
        } else {
            System.out.println("Pembagian   : Tidak bisa dibagi nol");
        }
    }
}
