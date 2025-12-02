import java.util.Scanner;

public class palindrom_possible {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int input1 = sc.nextInt();
        int temp = input1;
		int[] freq = new int[10];   //store freq 0 - 9 
		while(temp > 0) {
			int rem = temp % 10 ;
			freq[rem]++;
			temp /= 10;
		}
		int oddcount = 0;
		for(int i = 0 ; i < 10 ; i++) {
			if(freq[i] % 2 != 0) {
				oddcount++;
			}
		}
        if(oddcount>1){
            System.out.println("palindrome not possible");;
        }else{
            System.out.println("palindrom possible");;
        }
    }
}