import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("put the number:");
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();
        int reversedNumber = 0;
        int oldNumber = number;

        while (0 < number) {


            int lastDigit = number % 10;

            reversedNumber = reversedNumber * 10 + lastDigit;

            number = number / 10;



        }
        if (reversedNumber ==  oldNumber) {
           System.out.println("number is symetric");
        } else {
            System.out.println("number is not symetric");
        }
    }
    }