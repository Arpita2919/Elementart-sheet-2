import java.util.Scanner;
public class Get_Code_Through_string {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         String input1=sc.nextLine();
         String[] words=input1.split(" ");
         int totalLen=0;
         for(int i =0;i<words.length;i++){
             totalLen+=words[i].length();
            }
         while(totalLen>=10){
            int digitsum=0;
            int temp = totalLen;
            while(temp>0){
                digitsum+=temp%10;
                temp=temp/10;
            }
            totalLen=digitsum;
        }
        System.out.println(totalLen); 
	}
}