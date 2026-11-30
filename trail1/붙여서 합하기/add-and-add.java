import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String a = sc.next();
        String b = sc.next();
        
        int x  = Integer.parseInt(a + b);
        int y  = Integer.parseInt(b + a);

        System.out.println(x + y);
    }
}
