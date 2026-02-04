package Spicies.inputOutputArraysForLoopsMathSpicy1;
import java.util.Scanner;

public class spicy1 {
    public static void main(String[] args) {
        /*
        Here is a subset of the Fibonacci sequence:
        0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, …

        We label these values F0 = 0, F1 = 1, F2 = 1. 
        To get any of the next sequence, you add the 2 
        previous F numbers together.  For example, 

        F3 = F2 + F1
            = 1 + 1
            = 2 
        F4 = F3 + F2
            = 2 + 1
            = 3 

        Write a program where the user can input which 
        F number they want and your program will 
        compute it for them. 
        */

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter which Fibonacci number you want:");
        int fibNum = scanner.nextInt();
    }
}
