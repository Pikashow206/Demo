import java.util.*;

abstract class Calculation {
    abstract void add(int x,int y);

    int multiply(int x, int y) {
        return x * y;

    }
}
class Demo extends Calculation {

    // Implementing abstract method
    void add(int x, int y) {
        System.out.println("Addition: " + (x + y));
    }
}
public class Newclss {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculation  c = new Demo();

        System.out.print("enter first number;");
        int x = sc.nextInt();


        System.out.print("enter second number;");
        int y = sc.nextInt();

        c.add(x,y);

        System.out.print("enter the numbers for multiplication;");
        int result = c.multiply(x,y);
        System.out.print("multiplication is " + result);

        System.out.println("");
        
    }
}
