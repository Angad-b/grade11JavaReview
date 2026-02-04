package Milds.inputOutputVariablesMild1;
import java.util.Scanner;

public class mild1 {
    public static void main(String[] args) {
        /*
        program that asks for a user's name and then
        outputs "Hello NAME!", where NAME is the user's
        name they input. This output will go to the console.
        */
        Scanner scanner = new Scanner(System.in);
        System.out.println("What is your name?");
        String name = scanner.nextLine();
        System.out.println("Hello " + name + "!");
        scanner.close();
    }
}
