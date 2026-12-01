import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int[] a = new int[n1];
        int[] b = new int[n2];
        String answer = "No";

        for (int i = 0; i < n1; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < n2; i++) {
            b[i] = sc.nextInt();
        }

        for (int i = 0; i < (n1 - n2 + 1); i++) {
            if (a[i] == b[0]) {
                answer = matchesAt(a, b, i);
            }
        }

        System.out.println(answer);
    }


    public static String matchesAt(int[] a, int[] b, int i) {
        for (int j = 0; j < b.length; j++) {
            if (a[i + j] != b[j]) return "No";
        }
        return "Yes";
    }
}