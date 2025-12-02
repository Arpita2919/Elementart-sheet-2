import java.util.Scanner;
public class palindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int input1 = sc.nextInt();
        int original = input1;
        int rev=0;

        if(input1>=1 || input1<=25000){
          	while(input1>0){
              int digit = input1%10;
              rev = rev * 10 + digit;
              input1=input1/10;
            }
        }
         if(rev==original){
            System.out.println("palindrome");
        }else{
            System.out.println("mot palindrome");
        }
	}
}
