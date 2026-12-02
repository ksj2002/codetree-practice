import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int index = 0;
        int maxVal1 = Integer.MIN_VALUE;
        int maxVal2 = Integer.MIN_VALUE;
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        for (int i = 0; i < n; i++) {
            if (arr[i] > maxVal1) {
                maxVal1 = arr[i];
                index = i;
            }
        }

        System.out.print(maxVal1 + " ");

        for (int i = 0; i < n; i++) {
            if ((arr[i] > maxVal2) && (i != index)) {
                maxVal2 = arr[i];
            }
        }

        System.out.print(maxVal2);
    }
}

