// import java.util.Scanner;

// public class expt2 {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter Student Name: ");
//         String name = sc.nextLine();

//         System.out.print("Enter Registration Number: ");
//         int regNo = sc.nextInt();
//         sc.nextLine();   // clear buffer

//         System.out.print("Enter Department: ");
//         String dept = sc.nextLine();

//         System.out.println("\n--- Student Details ---");
//         System.out.println("Name: " + name);
//         System.out.println("Registration Number: " + regNo);
//         System.out.println("Department: " + dept);
//     }
// }





// import java.util.Scanner;

// public class expt2 {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter a number: ");
//         int num = sc.nextInt();

//         if (num % 2 == 0) {
//             System.out.println("Number is Even");
//         } else {
//             System.out.println("Number is Odd");
//         }
//     }
// }






// import java.util.Scanner;

// public class expt2 {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter first number: ");
//         int a = sc.nextInt();

//         System.out.print("Enter second number: ");
//         int b = sc.nextInt();

//         System.out.print("Enter third number: ");
//         int c = sc.nextInt();

//         int largest;

//         if (a >= b && a >= c) {
//             largest = a;
//         } else if (b >= a && b >= c) {
//             largest = b;
//         } else {
//             largest = c;
//         }

//         System.out.println("Largest number is: " + largest);
//     }
// }





import java.util.Scanner;

public class expt2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        String empName = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double basic = sc.nextDouble();

        double hra = 0.20 * basic;
        double da = 0.10 * basic;
        double total = basic + hra + da;

        System.out.println("\n--- Salary Details ---");
        System.out.println("Employee Name: " + empName);
        System.out.println("Basic Salary: " + basic);
        System.out.println("HRA: " + hra);
        System.out.println("DA: " + da);
        System.out.println("Total Salary: " + total);
    }
}
