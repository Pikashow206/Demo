import java.util.*;
public class neon{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter a number");

        int num = sc.nextInt();
        int square = num*num;

        int sum = 0;

        int rem = 0;

        while(square!=0){
            rem = square%10;
            sum+=rem;
            square= square/10;

        }
        if(sum==num){
            System.out.println("neon number");
        }
        else{
            System.out.println("not a neon number");
        }   
    }
}