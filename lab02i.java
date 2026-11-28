import java.util.Scanner;

public class lab02i {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[100];
        int count = 0;
        char answer;
        int biggest;

        do {
            System.out.print("Input value in Array at index " + count + ": ");
            numbers[count] = input.nextInt();
            count++;

            System.out.print("Do you want to add more (y/n)?: ");
            answer = input.next().charAt(0);

        } while ((answer == 'y' || answer == 'Y') && count < 100);

        biggest = numbers[0];

        for (int i = 1; i < count; i++) {
            if (numbers[i] > biggest) {
                biggest = numbers[i];
            }
        }

        System.out.println();
        System.out.println("The biggest number among in Array is: " + biggest);

        input.close();
    }
}
