// 1. Write a program to read two numbers from user and print their product. 
// import java.util.*;
// public class suvendu {
//     public static void main(String[]args){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("Enter the first number ");
//         int a=sc.nextInt();
//         System.out.print( "Enter the second number ");
//         int b=sc.nextInt();
//         System.out.println(+a+"*"+b+ "=" + a*b);
//         sc.close();
//     }   
// }

// 2.Write a program to print the square of a number passed through command line arguments. 

// public class suvendu {
//     public static void main(String[] args) {

//         // Check if argument is passed
//         if (args.length == 0) {
//             System.out.println("Please provide a number.");
//             return;
//         }
//         // Convert argument to integer
//         int num = Integer.parseInt(args[0]);

//         // Calculate square
//         int square = num * num;

//         // Display result
//         System.out.println("Square = " + square);
//     }
// }
// 3. Write a program to send the name and surname of a student through command line 
// arguments and print a welcome message for the student. 
// public class suvendu {
//     public static void main(String[] args) {

//         // Check if both name and surname are provided
//         if (args.length < 2) {
//             System.out.println("Please provide both name and surname.");
//             return;
//         }

//         String name = args[0];
//         String surname = args[1];

//         // Print welcome message
//         System.out.println("Welcome " + name + " " + surname + "!");
//     }
// }
// 4. Write a java program to find the largest number out of n natural numbers. 
// import java.util.Scanner;

// public class suvendu {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         // Read value of n
//         System.out.print("Enter how many numbers: ");
//         int n = sc.nextInt();

//         if (n <= 0) {
//             System.out.println("Please enter a positive value for n.");
//             return;
//         }

//         int max;

//         // Read first number
//         System.out.print("Enter number 1: ");
//         max = sc.nextInt();

//         // Read remaining numbers
//         for (int i = 2; i <= n; i++) {
//             System.out.print("Enter number " + i + ": ");
//             int num = sc.nextInt();

//             if (num > max) {
//                 max = num;
//             }
//         }

//         // Display largest number
//         System.out.println("Largest number = " + max);

//         sc.close();
//     }
// }

// 5. Write a java program to find the Fibonacci series & Factorial of a number using recursive 
// and non-recursive functions.

// import java.util.Scanner;

// public class suvendu {

//     // Recursive method for Fibonacci
//     static int fibRec(int n) {
//         if (n == 0 || n == 1)
//             return n;
//         return fibRec(n - 1) + fibRec(n - 2);
//     }

//     // Non-recursive method for Fibonacci
//     static void fibIter(int n) {
//         int a = 0, b = 1, c;

//         System.out.print("Fibonacci (Non-Recursive): ");

//         for (int i = 0; i < n; i++) {
//             System.out.print(a + " ");
//             c = a + b;
//             a = b;
//             b = c;
//         }
//         System.out.println();
//     }

//     // Recursive method for Factorial
//     static int factRec(int n) {
//         if (n == 0 || n == 1)
//             return 1;
//         return n * factRec(n - 1);
//     }

//     // Non-recursive method for Factorial
//     static int factIter(int n) {
//         int fact = 1;

//         for (int i = 1; i <= n; i++) {
//             fact = fact * i;
//         }
//         return fact;
//     }

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter a number: ");
//         int n = sc.nextInt();

//         // Fibonacci
//         System.out.println("\n--- Fibonacci Series ---");

//         System.out.print("Fibonacci (Recursive): ");
//         for (int i = 0; i < n; i++) {
//             System.out.print(fibRec(i) + " ");
//         }
//         System.out.println();

//         fibIter(n);

//         // Factorial
//         System.out.println("\n--- Factorial ---");

//         System.out.println("Factorial (Recursive): " + factRec(n));
//         System.out.println("Factorial (Non-Recursive): " + factIter(n));

//         sc.close();
//     }
// }
// 6.Write a java program to multiply two given matrices.

// import java.util.Scanner;

// public class suvendu{
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);
//         // Input rows and columns of first matrix
//         System.out.print("Enter rows of first matrix: ");
//         int r1 = sc.nextInt();

//         System.out.print("Enter columns of first matrix: ");
//         int c1 = sc.nextInt();

//         // Input rows and columns of second matrix
//         System.out.print("Enter rows of second matrix: ");
//         int r2 = sc.nextInt();

//         System.out.print("Enter columns of second matrix: ");
//         int c2 = sc.nextInt();

//         // Check if multiplication is possible
//         if (c1 != r2) {
//             System.out.println("Matrix multiplication is not possible.");
//             System.out.println("Columns of first matrix must equal rows of second matrix.");
//             return;
//         }

//         int[][] a = new int[r1][c1];
//         int[][] b = new int[r2][c2];
//         int[][] result = new int[r1][c2];

//         // Input first matrix
//         System.out.println("Enter elements of first matrix:");
//         for (int i = 0; i < r1; i++) {
//             for (int j = 0; j < c1; j++) {
//                 a[i][j] = sc.nextInt();
//             }
//         }

//         // Input second matrix
//         System.out.println("Enter elements of second matrix:");
//         for (int i = 0; i < r2; i++) {
//             for (int j = 0; j < c2; j++) {
//                 b[i][j] = sc.nextInt();
//             }
//         }

//         // Matrix multiplication
//         for (int i = 0; i < r1; i++) {
//             for (int j = 0; j < c2; j++) {
//                 result[i][j] = 0;

//                 for (int k = 0; k < c1; k++) {
//                     result[i][j] += a[i][k] * b[k][j];
//                 }
//             }
//         }

//         // Display result
//         System.out.println("Resultant Matrix:");

//         for (int i = 0; i < r1; i++) {
//             for (int j = 0; j < c2; j++) {
//                 System.out.print(result[i][j] + " ");
//             }
//             System.out.println();
//         }

//         sc.close();
//     }
// }

// 7.Write a Java program for sorting a given list of names in ascending order. 
// import java.util.*;

// import java.util.Arrays;
// public class suvendu {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         // Input number of names
//         System.out.print("Enter number of names: ");
//         int n = sc.nextInt();
//         sc.nextLine(); // Clear buffer

//         String[] names = new String[n];

//         // Input names
//         System.out.println("Enter " + n + " names:");
//         for (int i = 0; i < n; i++) {
//             names[i] = sc.nextLine();
//         }

//         // Sort names in ascending order
//         Arrays.sort(names);

//         // Display sorted names
//         System.out.println("\nNames in Ascending Order:");

//         for (String name : names) {
//             System.out.println(name);
//         }

//         sc.close();
//     }
// }

// 8. Write a Java program that checks whether a given string is a palindrome or not.   
// Ex: MADAM is a palindrome. 
// import java.util.Scanner;

// public class suvendu {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         // Input string
//         System.out.print("Enter a string: ");
//         String str = sc.nextLine();

//         String original = str;          // Store original string
//         String reverse = "";            // Store reversed string

//         // Reverse the string
//         for (int i = str.length() - 1; i >= 0; i--) {
//             reverse = reverse + str.charAt(i);
//         }

//         // Check palindrome
//         if (original.equalsIgnoreCase(reverse)) {
//             System.out.println(str + " is a Palindrome.");
//         } else {
//             System.out.println(str + " is NOT a Palindrome.");
//         }

//         sc.close();
//     }
// }
// 9.Write a java program to read n number of values in an array and display it in reverse order. 
// import java.util.Scanner;

// public class suvendu {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         // Read size of array
//         System.out.print("Enter number of elements: ");
//         int n = sc.nextInt();

//         int[] arr = new int[n];

//         // Input elements
//         System.out.println("Enter " + n + " elements:");
//         for (int i = 0; i < n; i++) {
//             arr[i] = sc.nextInt();
//         }

//         // Display in reverse order
//         System.out.println("Array in reverse order:");
//         for (int i = n - 1; i >= 0; i--) {
//             System.out.print(arr[i] + " ");
//         }

//         sc.close();
//     }
// }

// 10. Write a Java program to perform mathematical operations. Create a class called AddSub with methods to add and subtract. Create another class called MulDiv that extends from AddSub class to use the member data of the super class. MulDiv should have methods to multiply and divide A main function should access the methods and perform the mathematical operations

// import java.util.*;

// // Superclass
// public class suvendu{
//     public static void main(String[]args){
//          int a, b;
//          Scanner sc = new Scanner(System.in);
//          System.out.print("Enter first number: ");
//         a = sc.nextInt();

//         System.out.print("Enter second number: ");
//         b = sc.nextInt();

//         System.out.println("Addition = " + (a + b));
//         System.out.println("Subtraction = " + (a - b));
//         System.out.println("Multiplication = " + (a * b));
//         System.out.println("Division = " + (a / b));
//         System.out.println("Division = " + (a % b));
           
//             sc.close();
//     }
// }

    
   


