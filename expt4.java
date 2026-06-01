// public class expt4 { 
//     public static void main(String[] args) {

//         int num;
//         num = -3;

//         if (num > 0) {
//             System.out.println("Positive");
//         } else if (num < 0) {
//             System.out.println("Negative");
//         } else {
//             System.out.println("Zero");
//         }
//     }
// }

    

// public class expt4 {
//     public static void main(String[] args) {

//         int n = 5;   

//         System.out.println("First " + n + " even numbers are:");

//         for (int i = 1; i <= n; i++) {
//             System.out.println(2*i);
//         }
//     }
// }


// public class expt4 {
//     public static void main(String[] args) {

//         int num = 121;
//         int original = num;
//         int reverse = 0;

//         while (num > 0) {
//             int digit = num % 10;
//             reverse = reverse * 10 + digit;
//             num = num / 10;
//         }

//         if (original == reverse) {
//             System.out.println("Number is Palindrome");
//         } else {
//             System.out.println("Number is Not Palindrome");
//         }
//     }
// }



// public class expt4 {
//     public static void main(String[] args) {

//         int[] arr = {10, 20, 30, 40};
//         int sum = 0;

//         for (int i = 0; i < arr.length; i++) {
//             sum = sum + arr[i];
//         }

//         System.out.println("Sum of array elements = " + sum);
//     }
// }



// public class expt4 {
//     public static void main(String[] args) {

//         int[] arr = {12, 45, 7, 89, 23};
//         int largest = arr[0];

//         for (int i = 1; i < arr.length; i++) {
//             if (arr[i] > largest) {
//                 largest = arr[i];
//             }
//         }

//         System.out.println("Largest element = " + largest);
//     }
// }





// public class expt4{
//     public static void main(String[] args) {

//         int[][] a = {{1, 2}, {3, 4}};
//         int[][] b = {{5, 6}, {7, 8}};
//         int[][] sum = new int[2][2];

//         for (int i = 0; i < 2; i++) {
//             for (int j = 0; j < 2; j++) {
//                 sum[i][j] = a[i][j] + b[i][j];
//             }
//         }

//         System.out.println("Sum of matrices:");
//         for (int i = 0; i < 2; i++) {
//             for (int j = 0; j < 2; j++) {
//                 System.out.print(sum[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }
// }




// class Q7_VowelsConsonants {
//     public static void main(String[] args) {

//         String str = "java programming";
//         int vowels = 0;
//         int consonants = 0;

//         for (int i = 0; i < str.length(); i++) {
//             char ch = str.charAt(i);

//             if (ch >= 'a' && ch <= 'z') {
//                 if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
//                     vowels++;
//                 } else {
//                     consonants++;
//                 }
//             }
//         }

//         System.out.println("Vowels = " + vowels);
//         System.out.println("Consonants = " + consonants);
//     }
// }






public class expt4{
    public static void main(String[] args) {

        String str = "level";
        String reverse = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);
        }

        if (str.equals(reverse)) {
            System.out.println("String is Palindrome");
        } else {
            System.out.println("String is Not Palindrome");
        }
    }
}
