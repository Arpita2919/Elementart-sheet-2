import java.util.Scanner;
public class Create_PIN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int input1 = sc.nextInt();
        int input2 = sc.nextInt();
        int input3 = sc.nextInt();

        int a1 = input1 / 100;
        int a2 = (input1 / 10) % 10;
        int a3 = input1 % 10;

        int b1 = input2 / 100;
        int b2 = (input2 / 10) % 10;
        int b3 = input2 % 10;

        int c1 = input3 / 100;
        int c2 = (input3 / 10) % 10;
        int c3 = input3 % 10;

        int minUnits = Math.min(a3, Math.min(b3, c3));
        int minTens = Math.min(a2, Math.min(b2, c2));
        int minHundreds = Math.min(a1, Math.min(b1, c1));

        int maxDigit = a1;
        maxDigit = Math.max(maxDigit, a2);
        maxDigit = Math.max(maxDigit, a3);
        maxDigit = Math.max(maxDigit, b1);
        maxDigit = Math.max(maxDigit, b2);
        maxDigit = Math.max(maxDigit, b3);
        maxDigit = Math.max(maxDigit, c1);
        maxDigit = Math.max(maxDigit, c2);
        maxDigit = Math.max(maxDigit, c3);
        System.out.println( maxDigit * 1000 + minHundreds * 100 + minTens * 10 + minUnits);    
    }
}
