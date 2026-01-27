import java.util.Scanner;   

public class Fahhh {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter the number :");

        int num = sc.nextInt();
        int rev = 0;
        rev = num %10;

        while(num>10){
            

            num = num/10;
        }
        
        System.out.println("Last digit of number is :" + rev);

        System.out.println("First digit of number is :" + num);
        sc.close();

    }
}
