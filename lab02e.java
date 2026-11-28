import java.util.Scanner;
public class lab02e {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        double y;
        double z;
        double x;
        System.out.println("Program for calculating equation 1/x = 1/y + 1/z to find value of x");
        System.out.print("Please input y: ");
        y = input.nextDouble();
        System.out.print("Please input z: ");
        z = input.nextDouble();
        if(y==0 || z==0 || y+z==0){
            System.out.println("Invaild input. Please use values that do not make the denominator zero.");
        }else{
            x = (y*z)/(y+z);
            System.out.println("Result x = " +x);
        }
        input.close();
    }
}
