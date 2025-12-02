import java.util.Scanner;

public class String_code {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input1 = sc.nextLine();
        String[] words=input1.split(" ");
        String result="";
        for(int w=0;w<words.length;w++){
            String s = words[w].toLowerCase();
            int left=0;
            int right=s.length()-1;
            int sum=0;
            while(left<=right){
                int leftVal=s.charAt(left)-'a'+1;
                int rightVal=s.charAt(right)-'a'+1;
                if(left==right){
                    sum+=leftVal;
                }else{
                    sum+=Math.abs(leftVal-rightVal);
                }
                left++;
                right--;
            }
            result+=sum;
        }
        System.out.println(Integer.parseInt(result)); 
	}
}


// import java.util.*;

// public class String_code {

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String input1 = sc.nextLine();

//         // Split sentence into words by spaces
//         String[] words = input1.split(" ");
//         String result = "";

//         for (int w = 0; w < words.length; w++) {

//             String s = words[w].toLowerCase();
//             int left = 0;
//             int right = s.length() - 1;
//             int sum = 0;

//             while (left <= right) {

//                 // skip non-alphabet characters (safe handling)
//                 while (left <= right && (s.charAt(left) < 'a' || s.charAt(left) > 'z')) {
//                     left++;
//                 }
//                 while (left <= right && (s.charAt(right) < 'a' || s.charAt(right) > 'z')) {
//                     right--;
//                 }

//                 if (left > right) break;

//                 int leftVal = s.charAt(left) - 'a' + 1;
//                 int rightVal = s.charAt(right) - 'a' + 1;

//                 if (left == right) {
//                     // Middle character
//                     sum += leftVal;
//                 } else {
//                     // Difference of pair
//                     sum += Math.abs(leftVal - rightVal);
//                 }

//                 left++;
//                 right--;
//             }

//             // Append this word’s code
//             result += sum;
//         }

//         // Convert full concatenated result to integer
//         System.out.println(Integer.parseInt(result));
//     }
// }

// //BOTH ARE CORRECT