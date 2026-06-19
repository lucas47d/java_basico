import java.util.Scanner;

public class EX05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v ={3,7,1,9,4,6,2,8,5};
        for (int i = 1; i < v.length; i += 2) {
            System.out.println("v[" + i + "] = " + v[i]);
        }
        // v[1]=7  v[3]=9  v[5]=6  v[7]=8
        sc.close();
    }
}
