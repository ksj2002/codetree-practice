import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int sum = 0;

        for (int i = 0; i < 2; i++) {
            String st = sc.nextLine();
            String a = "";

            for (int j = 0; j < st.length(); j++) {
                if (st.charAt(j) >= '0' && st.charAt(j) <= '9') {
                    a += st.charAt(j);
                }
            }

            int x = Integer.parseInt(a);
            sum += x;
        }

        System.out.println(sum);
    }
}