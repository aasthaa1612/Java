public class expt3 {
    public static void main(String[] args) {
        byte b = 10;
        short s = 20;
        int i = 30;
        long l = 1000L;
        float f = 5.5F;
        double d = 10.25;
        char c = 'A';
        boolean flag1 = true;
        boolean flag2 = false;

        System.out.println("Arithmetic Operations:");
        System.out.println("Addition: " + (i + f));
        System.out.println("Subtraction: " + (d - i));
        System.out.println("Multiplication: " + (s * b));
        System.out.println("Division: " + (l / i));
        System.out.println("Modulus: " + (i % b));

        System.out.println("\nRelational Operations:");
        System.out.println("i > s: " + (i > s));
        System.out.println("b < s: " + (b < s));
        System.out.println("i == 30: " + (i == 30));
        System.out.println("f != d: " + (f != d));

        System.out.println("\nLogical Operations:");
        System.out.println("flag1 && flag2: " + (flag1 && flag2));
        System.out.println("flag1 || flag2: " + (flag1 || flag2));
        System.out.println("!flag1: " + (!flag1));

        i++;
        System.out.println("\nIncremented value of i: " + i);
        System.out.println("Character value: " + c);
    }
}
