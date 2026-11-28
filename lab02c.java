import java.util.Scanner;
public class lab02c {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        String[] questions = {" Feeling feverish and/or having chill?"
        ," Have there been any use of fever reducing medication within the last 24 hours not due to another health condition?" 
        ," A new cough that is not due to another health condition?"
        ," New chill that are not due  to another health condition?"
        ," A new sore throat that is not due to the health condition?"
        ," A new loss of taste or smell?"
        ," Have you had a positive taste for the virus that causes covid-19 disease within the last ten days?"
        ," In the past 14 days, Have you had close contact (withn about 6 feet for minutes or more) with someone with suspected or confirmed Covid-19?"};
        String[] answers = new String[8];
        System.out.println("=== Covid-19 Screen Health ===");
        for (int i=0; i<questions.length; i++){
            System.out.print("Q"+(i+1)+ "."+questions[i]+"(Yes/NO): ");
            answers[i] = input.nextLine();
        }
        System.out.println("\n------------------------------------------------------------");
        System.out.printf("%-15s | %-15s%n", "questions", "answers");
        System.out.println("--------------------------------------------------------------");
        for (int i=0; i<answers.length; i++){
            System.out.printf("%-15s | %-15s%n", "Q"+(i+1),answers[i]);
        }
        System.out.println("--------------------------------------------------------------");
        input.close();
    }
}
