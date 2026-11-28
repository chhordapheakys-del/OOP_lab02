import java.util.Scanner;

public class lab02j {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int option;
        double A, B, answer;
        char choice;

        do {
            System.out.println("===== Math Menu =====");
            System.out.println("1. Addition (+)");
            System.out.println("2. Subtraction (-)");
            System.out.println("3. Multiplication (x)");
            System.out.println("4. Division (/)");
            System.out.println("5. Quit");

            do {
                System.out.print("Please choose an option: ");
                option = input.nextInt();

                if (option < 1 || option > 5) {
                    System.out.println("Please choose an option again.");
                }

            } while (option < 1 || option > 5);

            if (option == 5) {
                System.out.println("Program ended.");
                break;
            }

            System.out.print("Please input value A: ");
            A = input.nextDouble();

            System.out.print("Please input value B: ");
            B = input.nextDouble();

            switch (option) {
                case 1:
                    answer = A + B;
                    System.out.println("Answer of A + B = " + answer);
                    break;

                case 2:
                    answer = A - B;
                    System.out.println("Answer of A - B = " + answer);
                    break;

                case 3:
                    answer = A * B;
                    System.out.println("Answer of A x B = " + answer);
                    break;

                case 4:
                    if (B == 0) {
                        System.out.println("Cannot divide by zero.");
                    } else {
                        answer = A / B;
                        System.out.println("Answer of A / B = " + answer);
                    }
                    break;
            }

            System.out.println();
            System.out.print("Do you want to continue? If no, go to Menu. Input your answer (y/n): ");
            choice = input.next().charAt(0);

            System.out.println();

        } while (choice == 'y' || choice == 'Y');

        input.close();
    }
}
