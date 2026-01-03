import java.util.*;
public class Patternsearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter text");
        String txt = sc.nextLine();
        System.out.println("Enter pattern");
        String patt = sc.nextLine();
        patSearch(txt,patt);
    }
    public static void patSearch(String s, String p){
        int pos = s.indexOf(p);
       // System.out.println(pos);
        while(pos>=0){
            System.out.println(pos+" ");
            pos = s.indexOf(p,pos+1);
        }
    }
}
