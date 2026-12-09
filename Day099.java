package Day099;
import java.util.Scanner;
public class Day099 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan nilai N: ");
        int n = in.nextInt();
        System.out.println("Bilangan prima dari 1 sampai " + n + ":");
        for (int i = 2; i <= n; i++) {
            boolean prima = true;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    prima = false;
                    break;
                }
            }
            if (prima) {
                System.out.print(i + " ");
            }
        }

    }
}
