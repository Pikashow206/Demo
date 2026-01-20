import java.util.Scanner;

public class lab1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter an integer:");
        int num = sc.nextInt();
        int fact = 1;
        for(int i = 1 ;i<=num;i++){
            fact = fact*i;
            

        }
        System.out.println("factorial is " + fact );
    }
}