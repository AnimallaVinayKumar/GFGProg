import java.util.*;
public class RevereString {
    public static void main(String[] args) {
        Scanner sc = new Scanner ( System. in);
        System.out.println("Enter a String");
        String a = sc.nextLine();
        String  b = "";
        int ptr = a.length()-1;
        while(ptr >= 0){
            b= b + a . charAt(ptr);
            ptr--;
        }
        System.out.println(b);
    }
}
