public class Abstraction {
    public static void main(String[] args) {
        Square s = new Square("orange",10);
        System.out.println(s.color);
        System.out.println(s.getArea());
        System.out.println(s.getColor());
    }
}
abstract class shape{
    String color ="Red";
    String getColor(){
        return color;
    }
    shape(String c){
        color = c;
    }
    abstract double getArea();
}

class Square extends shape{
    double side;

    Square(String c,double s) {
        super(c);
        side = s;
    }
    double getArea(){
        return side*side;
    }
    
}
