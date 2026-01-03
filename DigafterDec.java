import java.util.*;
public class DigafterDec {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter decimal Number ");
        String n = sc . nextLine();
        int pos = n.indexOf('.');
        if(pos<0){
            return ;
        }
        else{
            System.out.println( n.substring(pos+1));
        }
    }
}
