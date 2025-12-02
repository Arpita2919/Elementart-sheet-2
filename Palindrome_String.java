import java.util.Scanner;

public class Palindrome_String {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input1 = sc.nextLine();
        String rev = new StringBuilder(input1).reverse().toString();

        if (input1.equalsIgnoreCase(rev))
            System.out.println(rev);
        else
            System.out.println("not palindrome");
	
    }
}
