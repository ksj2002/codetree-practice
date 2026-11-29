import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char a = sc.next().charAt(0);

        if (a != 'z') {
            System.out.println((char) ((int) a + 1));
        }else {
            System.out.println('a');
        }
        
    }
}