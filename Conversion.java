import java.util.*;
public class Conversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // DECIMAL TO BINARY CONVERSION
        System.out.println("Enter a Number");
        int n = sc.nextInt();
        dectoBin(n);
    }
    public static void dectoBin(int n){
        String s ="";
        while(n > 0){
            s = (n % 2) + s;
            n = n/2;
        }
        System.out.println("========DECTOBIN conversion======");
        System.out.println(s);
        bintoDec(s);
    }
    public static void bintoDec(String s){
        int m = 0;
        int k =1;
        for(int i=s.length()-1;i>=0;i--){
            m = m + (s.charAt(i)-'0')*k;
            k = k * 2; 
        }
        System.out.println("========BINTODEC conversion======");
        System.out.println(m);
    }
}
