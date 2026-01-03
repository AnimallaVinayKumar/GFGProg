import java.util.*;
class LastOfNum{
    public static void main(String[] args) {
        System.out.println("Enter any number : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int y = Math.abs(n);        //Converts negative number into postive number
         System.out.println(y);
        int ans = y%10;
        System.out.println("Last digit of "+n+ "is "+ans);
        sc.close();
    }
}