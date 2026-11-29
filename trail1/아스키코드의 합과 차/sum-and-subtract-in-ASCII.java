import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char a = sc.next().charAt(0);
        char b = sc.next().charAt(0);
        
        int x = (int) a;
        int y = (int) b;
        
        System.out.print(x + y + " ");
        
        if (x > y) {
            System.out.println(x - y);
        }else  {
            System.out.println(y - x);
        }
    }
}