public class MethodOverload {
    // Method with two integer
    public static int add(int a, int b) {
        return a + b;
    }

    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println("Addition of two integer: " + add(1, 2));
        System.out.println("Addition of three integer: " + add(1, 2, 3));
        System.out.println("Addition of two double: " + add(1.43, 2.78));
        System.out.println("Maximum of 15 and 25 is :" + Math.max(15, 25));
        System.out.println("Minimum of 15 and 25 is :" + Math.min(15, 25));
        System.out.println("Square root of 81: "+Math.sqrt(81));
        System.out.println("power(2^3: "+Math.pow(2,3));

        
    }
}
