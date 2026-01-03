import java.math.BigInteger;
import java.util.*;
public class BigIntegerEx {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    //BigInteger Program
    //Add the integers with BigInteger
    System.out.println("Enter two Numbers: ");
    BigInteger A = sc.nextBigInteger();
    BigInteger B = sc.nextBigInteger();
    Operations(A,B);
    System.out.println("Enter a number for factorial");
    int a = sc.nextInt();
    System.out.println(factorial(a));
    }
    public static void Operations(BigInteger a, BigInteger b){
    BigInteger C = a.add(b);
    System.out.println("Addition with BigInteger" + C);
    BigInteger D = a.multiply(b);
    System.out.println("Multiply with BigInteger" + D);
    BigInteger E = b.divide(a);
    System.out.println("Division with BigInteger" + E);
    BigInteger F = b.subtract(a);
    System.out.println("Subtraction with BigInteger" + F);
    }
    public static BigInteger factorial(int a){
        BigInteger f = new BigInteger("1");
        for(int i=2;i<=a;i++){
            BigInteger x = BigInteger.valueOf(i);
            f = f.multiply(x); 
        } 
        return f;
    }
}
