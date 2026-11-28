import java.util.Scanner;
public class lab02d {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        int totalSeconds;
        int hours;
        int minutes;
        int seconds;
        System.out.print("Input number of seconds: ");
        totalSeconds = input.nextInt();
        hours = totalSeconds / 3600;
        minutes = (totalSeconds % 3600) / 60;
        seconds = totalSeconds % 60;
        System.out.printf("Time corresponding to %d second is :: %02d:%02d:%02d%n", totalSeconds, hours, minutes, seconds);
        input.close();
    }
}
