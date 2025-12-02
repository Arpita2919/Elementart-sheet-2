import java.util.Scanner;

public class Weight_hill_pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int input1 = sc.nextInt();
        int input2 = sc.nextInt();
        int input3 = sc.nextInt();
        int total = 0;

        for(int i = 1; i <= input1; i++){
            int weight = input2 + (i - 1) * input3;
            total += i * weight;
        }
        System.out.println(total);
    }
}
