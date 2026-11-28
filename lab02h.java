import java.util.Scanner;

public class lab02h {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int A, B, C, D, E;
        int smallest;

        System.out.print("Input value of A: ");
        A = input.nextInt();

        System.out.print("Input value of B: ");
        B = input.nextInt();

        System.out.print("Input value of C: ");
        C = input.nextInt();

        System.out.print("Input value of D: ");
        D = input.nextInt();

        System.out.print("Input value of E: ");
        E = input.nextInt();

        smallest = A;

        if (B < smallest) {
            smallest = B;
        }

        if (C < smallest) {
            smallest = C;
        }

        if (D < smallest) {
            smallest = D;
        }

        if (E < smallest) {
            smallest = E;
        }

        System.out.println();
        System.out.println("The smallest number among A, B, C, D and E is: " + smallest);

        input.close();
    }
}
