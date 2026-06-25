import java.util.Scanner;

public class EX06 {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        int[] v = { 10, 20, 30, 40, 50 };

        for (int i = v.length - 1; i >= 0; i--) {
            System.out.print(v[i] + " ");
        }
    }
}
