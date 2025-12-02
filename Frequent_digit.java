import java.util.Scanner;

public class Frequent_digit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int input1 = sc.nextInt();
        int input2 = sc.nextInt();
        int input3 = sc.nextInt();
        int input4 = sc.nextInt();
        int[] freq = new int[10];
        int[] nums = { input1, input2, input3, input4 };

        for (int i = 0; i < 4; i++) {

            int num = Math.abs(nums[i]);

            if (num == 0) {
                freq[0]++;
                continue;
            }

            while (num > 0) {
                int digit = num % 10;
                freq[digit]++;
                num /= 10;
            }
            
        }
        int maxDigit = 0;
        int maxCount = freq[0];

        for (int d = 1; d <= 9; d++) {
            if (freq[d] > maxCount || (freq[d] == maxCount && d > maxDigit)) {
                maxCount = freq[d];
                maxDigit = d;
            }
        }

        System.out.println(maxDigit); 
        
    }
}       
