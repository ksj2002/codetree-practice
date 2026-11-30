import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String a = sc.nextLine();
        String b = sc.nextLine();
        int cnt = 0;
        int answer = -1;

        for (int i  = 0; i < b.length(); i++) {

            a = a.charAt(a.length() - 1) + a.substring(0, a.length() -1);
            cnt++;

            if (a.equals(b)) {
                answer = cnt;
                break;
            }
        }

        System.out.println(answer);
    }
}