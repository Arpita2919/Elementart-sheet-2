import java.util.Scanner;

public class Weight_of_String {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input1 = sc.nextLine();
        int input2 = sc.nextInt();
        int total = 0;
        input1 = input1.toLowerCase();

        for (int i = 0; i < input1.length(); i++) {
            char ch = input1.charAt(i);

            if (ch >= 'a' && ch <= 'z') {

                if (input2 == 0 && (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')) {
                    continue;
                }

                total += (ch - 'a' + 1);
            }
        }

        System.out.println(total);
    }
}
    

