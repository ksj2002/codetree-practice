import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String st = sc.nextLine();

        for (int i  = 0; i < st.length(); i++) {
            char a = st.charAt(i);
            
            if (a >= 'a' && a <= 'z') {
                System.out.print((char) ( a - 'a' + 'A'));
            } else if (a >= 'A' && a <= 'Z') {
                System.out.print((char) ( a - 'A' + 'a'));
            }
        }
    }
}