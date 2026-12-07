package Day097;
import java.util.Scanner;
public class Day097 {
    static int faktorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * faktorial(n - 1);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan angka: ");
        int angka = input.nextInt();
        System.out.println("Hasil faktorial " + angka  + " adalah " + faktorial(angka));
    }
}
