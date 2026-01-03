//DAY BEFORE N DAYS
import java.util.*;
public class DayOfN {
    public static void main(String[] args) {
        // 0-->Sun ; 1-->Mon ; 2--> Tue ; 3-->Wed ; 4-->Thur ; 5-->Fri ; 6-->Sat
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the day (in numeric)");
        int d = sc.nextInt();
        System.out.println("Enter the number to which you want the day");
        int n = sc.nextInt();
        int x = n%7;
        int ans = d-x;
        if(ans>0){
            System.out.println(ans);
        } else{
            System.out.println(ans+7);
        }

    }
}
