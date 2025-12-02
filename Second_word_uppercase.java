import java.util.Scanner;

public class Second_word_uppercase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input1 = sc.nextLine();
        
        String[] words = input1.split(" ");
        if(words.length<2){
            System.out.println("LESS"); 
        }else{
          System.out.println(words[1].toUpperCase());        
        }
    
       
    }
}

