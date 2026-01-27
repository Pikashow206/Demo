import java.util.Scanner;

public class C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter  number");
        int num = sc.nextInt();
        int digit = 0;
        int sum =0;
        int rem=0;

        while(num!=0){
            rem= num %10;
            sum = sum + rem;
            digit = digit+1;
            num = num/10;



        }
        System.out.println("number of digits" +" " + digit);
        System.out.println("sum of digits" +" " + sum);
        sc.close();
    }
}
