import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int sum = 0;

        String st = Integer.toString(n);

        for (int i = 0; i < st.length(); i++) {
            int a = st.charAt(i) - '0';
            sum += a;
        }
        
        System.out.println(sum);
    }
}