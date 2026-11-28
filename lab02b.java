import java.util.Scanner;
public class lab02b {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        double rate;
        double riels;
        double dollars;
        System.out.println("Program for converting money in Riels to Dollars.");
        System.out.print("Please input conversation rate of 1 dollar in riels: ");
        rate = input.nextDouble();
        System.out.print("Please input money to exchange in Riels: ");
        riels = input.nextDouble();
        dollars = riels/rate;
        System.out.printf("%.0f Riels = %.2f USD%n",riels,dollars);
        input.close();
    }
}
