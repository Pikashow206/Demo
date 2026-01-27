import java.util.Scanner;

public class Arms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the number ");

        int num = sc.nextInt();

        int original_num = num;

        int digit = 0;

        int count = 0;

        while (num != 0) {
            digit = num % 10;

            count = count + (int) Math.pow(digit, 3);

            num = num / 10;

        }

        if (count == original_num) {
            System.out.print("the number is armstrong number");
        } else {
            System.out.print("the number is not armstrong number");
        }
    }

}
