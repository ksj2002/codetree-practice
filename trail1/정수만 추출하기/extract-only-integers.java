import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int sum = 0;

        for (int i = 0; i < 2; i++) {
            String st = sc.next();
            String s = "";

            for (int j = 0; j < st.length(); j++) {
                char c = st.charAt(j);

                if (c >= '0' && c <= '9') {
                    s += c;
                }else {
                    break;
                }
            }
            sum += Integer.parseInt(s);
        }
        System.out.println(sum);
    }
}