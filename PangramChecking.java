import java.util.*;

public class PangramChecking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any string");
        String s = sc.nextLine();
        System.out.println(isPangram(s));
        sc.close();
    }

    public static boolean isPangram(String s) {

        if (s == null || s.length() < 26)
            return false;

        boolean[] visited = new boolean[26];

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                visited[ch - 'a'] = true;
            } else if (ch >= 'A' && ch <= 'Z') {
                visited[ch - 'A'] = true;
            }
        }

        for (int i = 0; i < 26; i++) {
            if (!visited[i])
                return false;
        }

        return true;
    }
}
