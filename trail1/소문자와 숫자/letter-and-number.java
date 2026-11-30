import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String st = sc.nextLine();
        
        for (int i = 0; i < st.length(); i++) {
            char c = st.charAt(i);
            
            if (c >= 'a' && c <= 'z') {
                System.out.print(c);  
            }else if (c >= 'A' && c <= 'Z') {
                System.out.print((char) (c - 'A' + 'a'));
            }else if (c >= '0' && c <= '9') {
                System.out.print(c);
            }
        }
    }
}