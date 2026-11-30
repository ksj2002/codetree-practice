import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<String> list = new ArrayList<>();
        int cnt = 0;
        
        for (int i  = 0; ; i++){
            String st = sc.nextLine();

            if (st.equals("0")) break;

            if (i % 2 == 0) list.add(st);
            
            cnt++;
        }

        System.out.println(cnt);
        
        for (String s : list) {
            System.out.println(s);
        }
    }
}