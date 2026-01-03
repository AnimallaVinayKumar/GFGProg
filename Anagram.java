import java.util.*;

// Character in String 1  must be present in String 2 --> ie.. Anagram

public class Anagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two strings");
        String s = sc.nextLine();
        String t = sc.nextLine();
        System.out.println(Anagram(s,t));
    }
    /* METHOD - 1
    public static boolean Anagram(String s ,String t){
        if(s.length()!= t.length())
        {
            return false;
        }
        char a[] = s.toCharArray();
        Arrays.sort(a);
        s = new String(a);
        char  b[] = t.toCharArray();
        Arrays.sort(b);
        t = new String(b);
        return t.equals(s);
    }
    */
    static final int CHAR = 256;
   public static boolean Anagram(String s,String t){
    if(s.length()!=t.length()){
        return false;
    }
    int count[] = new int[CHAR];
    for(int i=0;i<s.length();i++){
        count[s.charAt(i)]--;
        count[t.charAt(i)]++;
    }
    for(int i=0;i<CHAR;i++)
    {
        if(count[i]!=0)
        {
            return false;
        }
    }
    return true;
   }
    
}
