import java.util.Scanner;
public class lab02f {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        int number;
        boolean isPrime = true;
        System.out.print("Input a number to check whether it is a prime number: ");
        number = input.nextInt();
        if(number<=1){
            isPrime = false;
        }else{
            for (int i=2; i<=Math.sqrt(number); i++){
                if (number%i==0){
                    isPrime = false;
                    System.out.println(number + "is not a prime number, because it is divisible by "+i+".");
                    break;
                }
            }
        }
        if (isPrime){
        System.out.println(number+ "is a prime number.");
        }else if (number<=1){
            System.out.println(number+ "is not a prime number.");
        }
        input.close();
    }
}
