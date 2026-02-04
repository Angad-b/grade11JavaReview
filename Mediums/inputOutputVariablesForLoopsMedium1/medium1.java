package Mediums.inputOutputVariablesForLoopsMedium1;
import java.util.Scanner;

public class medium1 {
    public static void main(String[] args) {
        /*
        a program to output a backwards count by 5’s from 
        100 down a number between 100 and 50 that is input 
        before the countdown begins. The program should stop 
        when the count would be greater than the number input. 
        For example the execution might be like this:

        Enter a number between 50 and 100 to stop at: 82
        100
        95
        90
        85
        */
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number between 50 and 100 to stop at:");
        int stopNum = scanner.nextInt();
        for (int i = 100; i > stopNum; i -= 5) {
            System.out.println(i);
        }
        scanner.close();
    }
}
