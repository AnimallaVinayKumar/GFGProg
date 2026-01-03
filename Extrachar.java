import java.util.*;
public class Extrachar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two strings ");
        String s1 =  sc.nextLine();
        String s2= sc.nextLine();
        FindExtra(s1,s2);
    }
    //Method 1
    public static  void FindExtra(String s, String t){
         if(s.length() > t.length()){
        String temp = s;
        s = t;
        t = temp;
    }
        char a1[] = s.toCharArray();
        Arrays.sort(a1);
        char a2[] = t.toCharArray();
        Arrays.sort(a2);
        int n = s.length();
        for(int i=0;i<n;i++){
            if(a1[i]!=a2[i]){
             System.out.println(a2[i]);
             return ;
            }
        }
            System.out.println(a2[n]);    
    }
   /*  METHOD -2 
   public static void FindExtra(String s , String t){
    int count[] = new int[26];
    int n = s.length();
    for(int i = 0 ;i<n ;i++){
        count[s.charAt(i)-'a']--;
        count[t.charAt(i)-'a']++;
    }
    count[t.charAt(n)-'a']++;
    for(int i=0;i<26;i++){
        if(count[i]==1){
            System.out.println((char)(i+'a'));
        }
    }
   }*/
 /*  //METHOD - 3
  public static void FindExtra(String s, String t){
    // Ensure t is always the longer string
    if(s.length() > t.length()){
        String temp = s;
        s = t;
        t = temp;
    }
    int res = 0;
    for(int i = 0; i < s.length(); i++){
        res ^= s.charAt(i);
        res ^= t.charAt(i);
    }
    res ^= t.charAt(t.length() - 1);
    System.out.println((char)res);
}*/
}
