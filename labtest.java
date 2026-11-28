/*import java.util.Scanner;
public class labtest {
    public static void main (String[]args){
        Scanner input = new Scanner(System.in);
        String[] questions = {"Hello me?", "ehfnvhbgd g?", "djfidsm?"};
        String[] answers = new String[3];
        System.out.println("==Covid test==");
        for (int i=0; i<questions.length; i++){
            System.out.print("Q"+(i+1)+questions[i]+("(Yes/No): "));
            answers[i] = input.nextLine();
        }
        System.out.println("===================================");
        System.out.printf("| %-15s  | %-15s |%n", "questons", "answers");
        System.out.println("===================================");
        for(int i=0; i<answers.length; i++){
            System.out.printf("| %-15s  | %-15s |%n", questions[i], answers[i]);
            System.out.println("--------------------------------");
        }
        input.close();
    }
}
*/
import java.util.Scanner;
public class labtest{
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        int hours;
        int minutes;
        int seconds;
        int totalSeconds;
        System.out.print("Input number of seconds: ");
        totalSeconds = input.nextInt();
        hours = totalSeconds/3600;
        minutes = (totalSeconds % 3600)/60;
        seconds = totalSeconds%60;
        System.out.printf("Time corresponding to %d seconds is: %02d::%02d::%02d", totalSeconds, hours, minutes, seconds);
        input.close();
    }
}