import java.util.Scanner;
public class lab02g {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String sentence;
        int vowel = 0;
        int consonant = 0;
        int space = 0;

        System.out.print("Input a sentence: ");
        sentence = input.nextLine();

        sentence = sentence.toLowerCase();

        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowel++;
            } else if (ch >= 'a' && ch <= 'z') {
                consonant++;
            } else if (ch == ' ') {
                space++;
            }
        }

        System.out.println("Count of vowel is: " + vowel);
        System.out.println("Count of consonant is: " + consonant);
        System.out.println("Count of space is: " + space);

        input.close();
    }
}
